"use strict";
const { Model } = require("sequelize");

module.exports = (sequelize, DataTypes) => {
  class SavingSimulation extends Model {
    static associate(models) {
      SavingSimulation.belongsTo(models.AppUser, {
        foreignKey: "user_id",
        targetKey: "id",
        as: "user",
      });

      SavingSimulation.hasMany(models.SimulationItem, {
        foreignKey: "simulation_id",
        sourceKey: "id",
        as: "items",
      });
    }
  }

  SavingSimulation.init(
    {
      id: {
        type: DataTypes.BIGINT.UNSIGNED,
        autoIncrement: true,
        primaryKey: true,
      },
      user_id: {
        type: DataTypes.BIGINT.UNSIGNED,
        allowNull: false,
      },
      simulation_name: {
        type: DataTypes.STRING(100),
        allowNull: true,
      },
      created_at: {
        type: DataTypes.DATE,
        allowNull: false,
        defaultValue: DataTypes.NOW,
      },
    },
    {
      sequelize,
      modelName: "saving_simulations",
      tableName: "saving_simulations",
      timestamps: false,
      name: {
        singular: "SavingSimulation",
        plural: "SavingSimulations",
      },
    },
  );

  return SavingSimulation;
};
