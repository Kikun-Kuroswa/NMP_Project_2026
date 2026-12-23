"use strict";
const { Model } = require("sequelize");

module.exports = (sequelize, DataTypes) => {
  class UserSettings extends Model {
    static associate(models) {
      UserSettings.belongsTo(models.AppUser, {
        foreignKey: "user_id",
        targetKey: "id",
        as: "user",
      });
    }
  }

  UserSettings.init(
    {
      user_id: {
        type: DataTypes.BIGINT.UNSIGNED,
        primaryKey: true,
        allowNull: false,
      },
      power_group_va: {
        type: DataTypes.INTEGER.UNSIGNED,
        allowNull: true,
      },
      tariff_per_kwh: {
        type: DataTypes.DECIMAL(12, 2),
        allowNull: false,
        defaultValue: 0.0,
      },
      monthly_budget: {
        type: DataTypes.DECIMAL(12, 2),
        allowNull: true,
      },
      notification_enabled: {
        type: DataTypes.BOOLEAN,
        allowNull: false,
        defaultValue: true,
      },
    },
    {
      sequelize,
      modelName: "user_settings",
      tableName: "user_settings",
      timestamps: true,
      createdAt: "created_at",
      updatedAt: "updated_at",
      name: {
        singular: "UserSettings",
        plural: "UserSettings",
      },
    },
  );

  return UserSettings;
};
