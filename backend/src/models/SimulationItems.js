"use strict";
const { Model } = require("sequelize");

module.exports = (sequelize, DataTypes) => {
  class SimulationItem extends Model {
    static associate(models) {
      SimulationItem.belongsTo(models.SavingSimulation, {
        foreignKey: "simulation_id",
        targetKey: "id",
        as: "simulation",
      });

      SimulationItem.belongsTo(models.Appliance, {
        foreignKey: "appliance_id",
        targetKey: "id",
        as: "appliance",
      });
    }
  }

  SimulationItem.init(
    {
      id: {
        type: DataTypes.BIGINT.UNSIGNED,
        autoIncrement: true,
        primaryKey: true,
      },
      simulation_id: {
        type: DataTypes.BIGINT.UNSIGNED,
        allowNull: false,
      },
      appliance_id: {
        type: DataTypes.BIGINT.UNSIGNED,
        allowNull: true,
      },
      appliance_name: {
        type: DataTypes.STRING(100),
        allowNull: false,
      },
      power_watt: {
        type: DataTypes.DECIMAL(10, 2),
        allowNull: false,
      },
      quantity: {
        type: DataTypes.INTEGER.UNSIGNED,
        allowNull: false,
      },
      original_hours_per_day: {
        type: DataTypes.DECIMAL(4, 2),
        allowNull: false,
      },
      reduced_hours_per_day: {
        type: DataTypes.DECIMAL(4, 2),
        allowNull: false,
      },
      days_per_month: {
        type: DataTypes.TINYINT.UNSIGNED,
        allowNull: false,
        defaultValue: 30,
      },
    },
    {
      sequelize,
      modelName: "simulation_items",
      tableName: "simulation_items",
      timestamps: false,
      name: {
        singular: "SimulationItem",
        plural: "SimulationItems",
      },
    },
  );

  return SimulationItem;
};
