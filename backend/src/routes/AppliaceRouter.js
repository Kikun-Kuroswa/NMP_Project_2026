const express = require("express");
const {
  getAppliances,
  getApplianceById,
  createAppliance,
  updateAppliance,
  deleteAppliance,
  getApplianceByUserId,
} = require("../controller/ApplianceController");
const router = express.Router();

router.get("/get", getAppliances);
router.get("/get/:user_id", getApplianceByUserId);
router.get("/get/:id", getApplianceById);
router.post("/create", createAppliance);
router.put("/update/:id", updateAppliance);
router.delete("/delete/:id", deleteAppliance);

module.exports = router;
