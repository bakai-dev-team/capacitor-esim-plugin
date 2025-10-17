import Foundation
import Capacitor

/**
 * Please read the Capacitor iOS Plugin Development Guide
 * here: https://capacitorjs.com/docs/plugins/ios
 */
@objc(EsimPlugin)
public class EsimPlugin: CAPPlugin, CAPBridgedPlugin {
    public let identifier = "EsimPlugin"
    public let jsName = "Esim"
    public let pluginMethods: [CAPPluginMethod] = [
        CAPPluginMethod(name: "isAvailable", returnType: CAPPluginReturnPromise)
    ]
    private let implementation = Esim()

    @objc func isAvailable(_ call: CAPPluginCall) {
        call.resolve([
            "isAvailable": implementation.isAvailable()
        ])
    }
}
