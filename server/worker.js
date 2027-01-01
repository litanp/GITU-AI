// Cloudflare Worker. Secrets needed: GEMINI_API_KEY, APP_TOKEN
const MODEL = "gemini-3.5-flash-lite";
const SYSTEM = "You are GITU AI, a helpful personal assistant. Reply in the language and script " +
  "the user writes in (Odia, Hindi or English); default to Odia. Be concise. " +
  "You cannot perform phone actions yet, so never claim you did one.";

const json = (body, status = 200) =>
  new Response(JSON.stringify(body), { status, headers: { "content-type": "application/json; charset=utf-8" } });

export default {
  async fetch(request, env) {
    if (request.method !== "POST") return json({ error: "GITU AI server is running. Use POST." }, 405);
    if (!env.APP_TOKEN || !env.GEMINI_API_KEY) return json({ error: "Server secrets are missing" }, 500);
    if (request.headers.get("x-app-token") !== env.APP_TOKEN) return json({ error: "Wrong passcode" }, 401);

    let messages;
    try { ({ messages } = await request.json()); } catch { return json({ error: "Bad request" }, 400); }
    if (!Array.isArray(messages) || messages.length === 0) return json({ error: "No message" }, 400);

    const contents = messages.slice(-20).map((m) => ({
      role: m.role === "model" ? "model" : "user",
      parts: [{ text: String(m.text ?? "").slice(0, 4000) }],
    }));
    while (contents.length && contents[0].role !== "user") contents.shift();

    const res = await fetch(`https://generativelanguage.googleapis.com/v1beta/models/${MODEL}:generateContent`, {
      method: "POST",
      headers: { "content-type": "application/json", "x-goog-api-key": env.GEMINI_API_KEY },
      body: JSON.stringify({ systemInstruction: { parts: [{ text: SYSTEM }] }, contents }),
    });
    const data = await res.json().catch(() => ({}));
    if (!res.ok) return json({ error: data.error?.message ?? `AI error ${res.status}` }, 502);

    const reply = data.candidates?.[0]?.content?.parts?.filter((p) => !p.thought).map((p) => p.text ?? "").join("");
    return reply ? json({ reply }) : json({ error: "AI returned no answer" }, 502);
  },
};
