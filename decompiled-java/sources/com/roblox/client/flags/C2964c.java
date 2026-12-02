package com.roblox.client.flags;

import bi.InterfaceC1335g;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.roblox.client.flags.c */
/* JADX INFO: loaded from: classes2.dex */
public class C2964c implements InterfaceC1335g {

    /* JADX INFO: renamed from: a */
    public HashMap<String, C2962a> f11708a = new HashMap<>();

    @Override // bi.InterfaceC1335g
    /* JADX INFO: renamed from: S0 */
    public C2962a mo7064S0(String str) {
        return this.f11708a.get(str);
    }

    @Override // bi.InterfaceC1335g
    /* JADX INFO: renamed from: Z3 */
    public Set<Map.Entry<String, C2962a>> mo7065Z3() {
        return this.f11708a.entrySet();
    }

    /* JADX INFO: renamed from: f6 */
    public void m15497f6(String str, C2962a c2962a) {
        this.f11708a.put(str, c2962a);
    }
}
