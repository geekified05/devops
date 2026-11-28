const http = require('http');

http.createServer((req, res) => {
    res.end("Welcome to DevOps Lab");
}).listen(3000);
