package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.Camera2Config;
import java.util.Set;
import p144g0.C5510g0;
import p144g0.C5547p1;
import p144g0.C5569v;
import p144g0.C5577x;
import p297n0.AbstractC8483h1;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8510m0;
import p297n0.InterfaceC8515n0;
import p433s0.InterfaceC10865m;
import p607z.C13436a0;
import p607z.C13526l2;
import p607z.C13586t2;

/* JADX INFO: loaded from: classes.dex */
public final class Camera2Config {

    public static final class DefaultProvider implements C5510g0.b {
        @Override // p144g0.C5510g0.b
        public C5510g0 getCameraXConfig() {
            return Camera2Config.m1278c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ InterfaceC8498j4 m1276a(Context context) {
        return new C13586t2(context);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC8510m0 m1277b(Context context, Object obj, Set set) throws C5547p1 {
        try {
            return new C13526l2(context, obj, set);
        } catch (C5577x e10) {
            throw new C5547p1(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C5510g0 m1278c() {
        InterfaceC8515n0.a aVar = new InterfaceC8515n0.a() { // from class: x.a
            @Override // p297n0.InterfaceC8515n0.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC8515n0 mo35001a(Context context, AbstractC8483h1 abstractC8483h1, C5569v c5569v, long j10, C5510g0 c5510g0, InterfaceC10865m interfaceC10865m) {
                return new C13436a0(context, abstractC8483h1, c5569v, j10, c5510g0, interfaceC10865m);
            }
        };
        InterfaceC8510m0.a aVar2 = new InterfaceC8510m0.a() { // from class: x.b
            @Override // p297n0.InterfaceC8510m0.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC8510m0 mo34993a(Context context, Object obj, Set set) {
                return Camera2Config.m1277b(context, obj, set);
            }
        };
        return new C5510g0.a().m25185c(aVar).m25187e(aVar2).m25191i(new InterfaceC8498j4.c() { // from class: x.c
            @Override // p297n0.InterfaceC8498j4.c
            /* JADX INFO: renamed from: a */
            public final InterfaceC8498j4 mo34944a(Context context) {
                return Camera2Config.m1276a(context);
            }
        }).m25186d(0).m25188f(true).m25183a();
    }
}
