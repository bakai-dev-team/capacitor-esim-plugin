import Foundation
import CoreTelephony

@objc public class Esim: NSObject {
    @objc func isAvailable() -> Bool {
        var supported = false

        if #available(iOS 12.1, *) {
            let provisioning = CTCellularPlanProvisioning()
            supported = provisioning.supportsCellularPlan()
        }

        return supported
    }
}
