package com.roblox.universalapp.applifecyclenativeadapter;

import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;

/* JADX INFO: loaded from: classes2.dex */
public class JNIAppLifecycleNativeAdapter implements InterfaceC0710p {

    /* JADX INFO: renamed from: com.roblox.universalapp.applifecyclenativeadapter.JNIAppLifecycleNativeAdapter$a */
    public static /* synthetic */ class C3168a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12853a;

        static {
            int[] iArr = new int[AbstractC0702l.a.values().length];
            f12853a = iArr;
            try {
                iArr[AbstractC0702l.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12853a[AbstractC0702l.a.ON_PAUSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12853a[AbstractC0702l.a.ON_STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static native void setActive();

    public static native void setHidden();

    public static native void setInactive();

    @Override // androidx.p637lifecycle.InterfaceC0710p
    /* JADX INFO: renamed from: g */
    public void mo3605g(@NonNull InterfaceC0716s interfaceC0716s, @NonNull AbstractC0702l.a aVar) {
        int i10 = C3168a.f12853a[aVar.ordinal()];
        if (i10 == 1) {
            setActive();
        } else if (i10 == 2) {
            setInactive();
        } else {
            if (i10 != 3) {
                return;
            }
            setHidden();
        }
    }
}
