package com.example.hotspotip;

import de.robv.android.xposed.*;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class Hook implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"android".equals(lpparam.packageName)) return;
        try {
            Class<?> c = XposedHelpers.findClass(
                "android.net.ip.IpServer", lpparam.classLoader);
            int n = XposedBridge.hookAllMethods(c,
                "getRandomWifiIPv4Address",
                XC_MethodReplacement.returnConstant("192.168.43.1")).size();
            XposedBridge.log("HotspotIP: hooked " + n + " method(s)");
        } catch (Throwable t) {
            XposedBridge.log("HotspotIP: failed " + t);
        }
    }
}
