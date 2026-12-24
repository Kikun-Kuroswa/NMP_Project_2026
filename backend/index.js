const express = require("express");
const { ApplianceRouter } = require("./src/routes");
const app = express();
const port = 3001;

require("dotenv").config();
app.use(express.urlencoded({ extended: true }));
app.use(express.json());

app.use("/appliance", ApplianceRouter);

// test API jalan atau tidak
app.get("/", (req, res) => res.send("Hello World!"));
app.listen(port, () => console.log(`Example app listening on port ${port}!`));
