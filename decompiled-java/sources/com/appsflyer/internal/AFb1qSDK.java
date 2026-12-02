package com.appsflyer.internal;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AFb1qSDK {

    /* JADX INFO: renamed from: d */
    public final Map<String, Object> f7587d = new HashMap();
    public Map<String, Object> AFKeystoreWrapper = new HashMap();

    public final void AFLogger(Map<String, Object> map) {
        if (!this.f7587d.isEmpty()) {
            map.put("partner_data", this.f7587d);
        }
        if (this.AFKeystoreWrapper.isEmpty()) {
            return;
        }
        AFj1iSDK.AFLogger(map).put("partner_data", this.AFKeystoreWrapper);
        this.AFKeystoreWrapper = new HashMap();
    }
}
