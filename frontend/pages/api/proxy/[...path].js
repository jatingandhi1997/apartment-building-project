import httpProxy from "http-proxy";

const proxy = httpProxy.createProxyServer();

export const config = { api: { bodyParser: false } };

const target = process.env.BACKEND_URL || "http://localhost:8083";

export default function handler(req, res) {
  return new Promise((resolve) => {
    // remove /api/proxy prefix
    let newUrl = req.url.replace(/^\/api\/proxy/, "");

    // backend expects /api/building
    req.url = "/api" + newUrl;

    console.log("→ Forwarding to backend:", target + req.url);

    proxy.web(
      req,
      res,
      { target, changeOrigin: true },
      (err) => {
        console.error("Proxy Error:", err);
        res.status(500).json({ error: "Proxy failed" });
        resolve();
      }
    );

    proxy.on("close", resolve);
  });
}