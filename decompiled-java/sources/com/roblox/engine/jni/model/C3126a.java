package com.roblox.engine.jni.model;

/* JADX INFO: renamed from: com.roblox.engine.jni.model.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3126a extends PlatformParams {

    /* JADX INFO: renamed from: a */
    public boolean f12690a;

    /* JADX INFO: renamed from: b */
    public boolean f12691b;

    /* JADX INFO: renamed from: c */
    public boolean f12692c;

    /* JADX INFO: renamed from: d */
    public boolean f12693d;

    public C3126a(PlatformParams platformParams) {
        copy(platformParams);
    }

    /* JADX INFO: renamed from: a */
    public final void m16311a(C3126a c3126a) {
        this.f12690a = c3126a.f12690a;
        this.f12691b = c3126a.f12691b;
        this.f12692c = c3126a.f12692c;
        this.f12693d = c3126a.f12693d;
    }

    @Override // com.roblox.engine.jni.model.PlatformParams
    public void copy(PlatformParams platformParams) {
        super.copy(platformParams);
        if (platformParams instanceof C3126a) {
            m16311a((C3126a) platformParams);
        }
    }
}
