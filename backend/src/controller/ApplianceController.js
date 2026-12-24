// controller untuk appliaces

const { Appliance } = require("../models");

const getAppliances = async (req, res) => {
  try {
    const appliances = await Appliance.findAll();
    return res.status(200).json(appliances);
  } catch (error) {
    console.error("Failed to get appliances:", error);
    return res.status(500).json({ message: "Failed to get appliances" });
  }
};

const getApplianceById = (req, res) => {};

const createAppliance = (req, res) => {};

const updateAppliance = (req, res) => {};

const deleteAppliance = (req, res) => {};

module.exports = {
  getAppliances,
  getApplianceById,
  createAppliance,
  updateAppliance,
  deleteAppliance,
};
