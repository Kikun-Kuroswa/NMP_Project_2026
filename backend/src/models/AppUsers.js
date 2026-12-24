"use strict";
const { Model } = require("sequelize");

module.exports = (sequelize, DataTypes) => {
  class AppUser extends Model {
    static associate(models) {
      AppUser.hasMany(models.Appliance, {
        foreignKey: "user_id",
        sourceKey: "id",
        as: "appliances",
      });

      AppUser.hasOne(models.UserSettings, {
        foreignKey: "user_id",
        sourceKey: "id",
        as: "settings",
      });

      AppUser.hasMany(models.SavingSimulation, {
        foreignKey: "user_id",
        sourceKey: "id",
        as: "simulations",
      });
    }
  }

  AppUser.init(
    {
      id: {
        type: DataTypes.BIGINT.UNSIGNED,
        autoIncrement: true,
        primaryKey: true,
      },
      firebase_uid: {
        type: DataTypes.STRING(128),
        allowNull: false,
        unique: true,
      },
      email: {
        type: DataTypes.STRING(255),
        allowNull: true,
        unique: true,
      },
      display_name: {
        type: DataTypes.STRING(100),
        allowNull: true,
      },
    },
    {
      sequelize,
      modelName: "app_users",
      tableName: "app_users",
      timestamps: true,
      createdAt: "created_at",
      updatedAt: "updated_at",
      name: {
        singular: "AppUser",
        plural: "AppUsers",
      },
    },
  );

  return AppUser;
};
