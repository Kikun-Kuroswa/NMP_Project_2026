"use strict";
const { Model } = require("sequelize");

module.exports = (sequelize, DataTypes) => {
  class Appliance extends Model {
    static associate(models) {
      Appliance.belongsTo(models.AppUser, {
        foreignKey: "user_id",
        targetKey: "id",
        as: "user",
      });

      Appliance.hasMany(models.SimulationItem, {
        foreignKey: "appliance_id",
        sourceKey: "id",
        as: "simulation_items",
      });
    }
  }

  Appliance.init(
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
      name: {
        type: DataTypes.STRING(100),
        allowNull: false,
      },
      power_watt: {
        type: DataTypes.DECIMAL(10, 2),
        allowNull: false,
      },
      unit_quantity: {
        type: DataTypes.INTEGER.UNSIGNED,
        allowNull: false,
        defaultValue: 1,
      },
      usage_per_hour: {
        type: DataTypes.DECIMAL(2, 0),
        allowNull: false,
      },
      category: {
        type: DataTypes.STRING(100),
        allowNull: false,
      },
      is_active: {
        type: DataTypes.BOOLEAN,
        allowNull: false,
        defaultValue: true,
      },
    },
    {
      sequelize,
      modelName: "appliances",
      tableName: "appliances",
      timestamps: true,
      createdAt: "created_at",
      updatedAt: "updated_at",
      name: {
        singular: "Appliance",
        plural: "Appliances",
      },
    },
  );

  return Appliance;
};
