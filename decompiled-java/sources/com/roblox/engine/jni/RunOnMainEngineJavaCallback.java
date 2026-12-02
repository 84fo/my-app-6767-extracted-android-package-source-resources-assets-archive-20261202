package com.roblox.engine.jni;

import android.os.Handler;
import com.roblox.engine.jni.autovalue.NativePurchaseContext;
import com.roblox.engine.jni.model.NativeTextBoxInfo;

/* JADX INFO: loaded from: classes2.dex */
public class RunOnMainEngineJavaCallback extends EngineJavaCallbackWrapper {

    /* JADX INFO: renamed from: b */
    public Handler f12510b;

    public RunOnMainEngineJavaCallback(Handler handler, EngineJavaCallback2 engineJavaCallback2) {
        super(engineJavaCallback2);
        this.f12510b = handler;
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: a */
    public void mo15562a(final int i10) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.9
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15562a(i10);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: b */
    public void mo15563b(final long j10) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.14
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15563b(j10);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: c */
    public void mo16172c(final int i10) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.18
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo16172c(i10);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: d */
    public void mo16173d() {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.2
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo16173d();
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: e */
    public void mo15564e(final String str) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.10
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15564e(str);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: f */
    public void mo15565f(final String str, final String str2) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.13
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15565f(str, str2);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: g */
    public void mo16174g(final String str) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.15
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo16174g(str);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: h */
    public void mo16175h() {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.16
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo16175h();
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: i */
    public void mo16176i(final String str, final String str2) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.12
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo16176i(str, str2);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: j */
    public void mo15566j(final long j10, final String str) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.4
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15566j(j10, str);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: k */
    public void mo15567k(final long j10, final String str, final String str2) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.3
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15567k(j10, str, str2);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: l */
    public void mo15568l(final long j10, final String str, final NativePurchaseContext nativePurchaseContext) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.7
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15568l(j10, str, nativePurchaseContext);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: m */
    public void mo15569m(final long j10, final String str, final String str2) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.8
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15569m(j10, str, str2);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: n */
    public void mo15570n(final long j10, final String str, final String str2) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.6
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15570n(j10, str, str2);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: o */
    public void mo15571o(final long j10, final String str, final String str2, final String str3) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.5
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15571o(j10, str, str2, str3);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: p */
    public void mo16177p(final String str) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.17
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo16177p(str);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: q */
    public void mo15572q(final int i10) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.11
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo15572q(i10);
            }
        });
    }

    @Override // com.roblox.engine.jni.EngineJavaCallbackWrapper, com.roblox.engine.jni.EngineJavaCallback2
    /* JADX INFO: renamed from: r */
    public void mo16178r(final long j10, final boolean z10, final byte[] bArr, final NativeTextBoxInfo nativeTextBoxInfo) {
        this.f12510b.post(new Runnable() { // from class: com.roblox.engine.jni.RunOnMainEngineJavaCallback.1
            @Override // java.lang.Runnable
            public void run() {
                RunOnMainEngineJavaCallback.super.mo16178r(j10, z10, bArr, nativeTextBoxInfo);
            }
        });
    }
}
