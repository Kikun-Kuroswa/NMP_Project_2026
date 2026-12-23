const { DataTypes } = require("sequelize");
const sequelize = require("../config/config");
const Appliances = require("./Appliances");
const AppUsers = require("./AppUsers");
const UserSettings = require("./UserSettings");
const SavingSimulations = require("./SavingSimulations");
const SimulationItems = require("./SimulationItems");
const db = {};

db.Appliance = Appliances(sequelize, DataTypes);
db.AppUser = AppUsers(sequelize, DataTypes);
db.UserSettings = UserSettings(sequelize, DataTypes);
db.SavingSimulation = SavingSimulations(sequelize, DataTypes);
db.SimulationItem = SimulationItems(sequelize, DataTypes);

// db.Appliance.associate(db) //concept
// Object.values(db).forEach(model => model.associate(db));
for (const key of Object.keys(db)) {
  db[key].associate(db);
}

module.exports = db;
