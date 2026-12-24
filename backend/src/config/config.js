require("dotenv").config();
const Sequlize = require("sequelize");
console.log("usernya " + process.env.DB_USER);

koneksi = {
  user: process.env.DB_USER,
  host: process.env.DB_HOST,
  pass: process.env.DB_PASS,
  database: process.env.DB_DBNAME,
  port: process.env.DB_PORT,
  dialect: "mysql",
};

const sequelize = new Sequlize(koneksi.database, koneksi.user, koneksi.pass, {
  host: koneksi.host,
  port: koneksi.port,
  dialect: koneksi.dialect,
});

module.exports = sequelize;
