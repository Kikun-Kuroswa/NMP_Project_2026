// controller untuk appliaces

const { Appliance } = require("../models");

// fungsi untuk mendapatkan semua appliances
const getAppliances = async (req, res) => {
  try {
    const appliances = await Appliance.findAll();
    return res.status(200).json(appliances);
  } catch (error) {
    console.error("Failed to get appliances:", error);
    return res.status(500).json({ message: "Failed to get appliances" });
  }
};

// fungsi untuk mendapatkan appliance berdasarkan id appliancenya
const getApplianceById = async (req, res) => {
  try {
    const { id } = req.params;
    const appliance = await Appliance.findByPk(id);
    if (!appliance) {
      return res.status(404).json({ message: "Appliance not found" });
    }
    return res.status(200).json(appliance);
  } catch (error) {
    console.error("Failed to get appliance:", error);
    return res.status(500).json({ message: "Failed to get appliance" });
  }
};

// fungsi untuk mendapatkan appliance berdasarkan user_id
const getApplianceByUserId = async (req, res) => {
  try {
    const { user_id } = req.params;
    const appliances = await Appliance.findAll({ where: { user_id } });
    return res.status(200).json(appliances);
  } catch (error) {
    console.error("Failed to get appliances by user ID:", error);
    return res
      .status(500)
      .json({ message: "Failed to get appliances by user ID" });
  }
};

// fungsi untuk membuat appliance baru
const createAppliance = async (req, res) => {
  try {
    const {
      user_id,
      name,
      power_watt,
      unit_quantity,
      usage_per_hour,
      category,
      is_active,
    } = req.body;

    const appliance = await Appliance.create({
      user_id,
      name,
      power_watt,
      unit_quantity,
      usage_per_hour,
      category,
      is_active,
    });

    return res.status(201).json(appliance);
  } catch (error) {
    console.error("Failed to create appliance:", error);
    return res.status(500).json({ message: "Failed to create appliance" });
  }
};

// fungsi untuk update appliance berdasarkan id appliancenya
const updateAppliance = async (req, res) => {
  try {
    const { id } = req.params;

    const {
      user_id,
      name,
      power_watt,
      unit_quantity,
      usage_per_hour,
      category,
      is_active,
    } = req.body;

    const appliance = await Appliance.findByPk(id);
    if (!appliance) {
      return res.status(404).json({ message: "Appliance not found" });
    }

    await appliance.update({
      user_id,
      name,
      power_watt,
      unit_quantity,
      usage_per_hour,
      category,
      is_active,
    });

    if (!appliance) {
      return res.status(404).json({ message: "Appliance not found" });
    }
    await appliance.update({ name, description, powerConsumption });
    return res.status(200).json(appliance);
  } catch (error) {
    console.error("Failed to update appliance:", error);
    return res.status(500).json({ message: "Failed to update appliance" });
  }
};

// fungsi untuk menghapus appliance berdasarkan id appliancenya
const deleteAppliance = async (req, res) => {
  try {
    const { id } = req.params;
    const appliance = await Appliance.findByPk(id);
    if (!appliance) {
      return res.status(404).json({ message: "Appliance not found" });
    }
    await appliance.destroy();
    return res.status(200).json({ message: "Appliance deleted successfully" });
  } catch (error) {
    console.error("Failed to delete appliance:", error);
    return res.status(500).json({ message: "Failed to delete appliance" });
  }
};

module.exports = {
  getAppliances,
  getApplianceById,
  getApplianceByUserId,
  createAppliance,
  updateAppliance,
  deleteAppliance,
};
