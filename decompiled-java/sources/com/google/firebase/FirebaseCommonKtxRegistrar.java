package com.google.firebase;

import androidx.annotation.Keep;
import com.github.luben.zstd.BuildConfig;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p019av.AbstractC1003l0;
import p019av.C1046v1;
import p293mf.InterfaceC8055a;
import p293mf.InterfaceC8056b;
import p293mf.InterfaceC8057c;
import p293mf.InterfaceC8058d;
import p335of.C9643c;
import p335of.C9648e0;
import p335of.C9662r;
import p335of.InterfaceC9645d;
import p335of.InterfaceC9651g;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/google/firebase/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", BuildConfig.FLAVOR, "Lof/c;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: com.google.firebase.FirebaseCommonKtxRegistrar$a */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class C2836a<T> implements InterfaceC9651g {

        /* JADX INFO: renamed from: a */
        public static final C2836a<T> f11227a = new C2836a<>();

        @Override // p335of.InterfaceC9651g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC1003l0 create(InterfaceC9645d interfaceC9645d) {
            Object objMo38647f = interfaceC9645d.mo38647f(C9648e0.m38653a(InterfaceC8055a.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo38647f, "get(...)");
            return C1046v1.m5951b((Executor) objMo38647f);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.FirebaseCommonKtxRegistrar$b */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class C2837b<T> implements InterfaceC9651g {

        /* JADX INFO: renamed from: a */
        public static final C2837b<T> f11228a = new C2837b<>();

        @Override // p335of.InterfaceC9651g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC1003l0 create(InterfaceC9645d interfaceC9645d) {
            Object objMo38647f = interfaceC9645d.mo38647f(C9648e0.m38653a(InterfaceC8057c.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo38647f, "get(...)");
            return C1046v1.m5951b((Executor) objMo38647f);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.FirebaseCommonKtxRegistrar$c */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class C2838c<T> implements InterfaceC9651g {

        /* JADX INFO: renamed from: a */
        public static final C2838c<T> f11229a = new C2838c<>();

        @Override // p335of.InterfaceC9651g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC1003l0 create(InterfaceC9645d interfaceC9645d) {
            Object objMo38647f = interfaceC9645d.mo38647f(C9648e0.m38653a(InterfaceC8056b.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo38647f, "get(...)");
            return C1046v1.m5951b((Executor) objMo38647f);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.FirebaseCommonKtxRegistrar$d */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class C2839d<T> implements InterfaceC9651g {

        /* JADX INFO: renamed from: a */
        public static final C2839d<T> f11230a = new C2839d<>();

        @Override // p335of.InterfaceC9651g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC1003l0 create(InterfaceC9645d interfaceC9645d) {
            Object objMo38647f = interfaceC9645d.mo38647f(C9648e0.m38653a(InterfaceC8058d.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objMo38647f, "get(...)");
            return C1046v1.m5951b((Executor) objMo38647f);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<C9643c<?>> getComponents() {
        C9643c c9643cM38631d = C9643c.m38614e(C9648e0.m38653a(InterfaceC8055a.class, AbstractC1003l0.class)).m38629b(C9662r.m38698k(C9648e0.m38653a(InterfaceC8055a.class, Executor.class))).m38633f(C2836a.f11227a).m38631d();
        Intrinsics.checkNotNullExpressionValue(c9643cM38631d, "build(...)");
        C9643c c9643cM38631d2 = C9643c.m38614e(C9648e0.m38653a(InterfaceC8057c.class, AbstractC1003l0.class)).m38629b(C9662r.m38698k(C9648e0.m38653a(InterfaceC8057c.class, Executor.class))).m38633f(C2837b.f11228a).m38631d();
        Intrinsics.checkNotNullExpressionValue(c9643cM38631d2, "build(...)");
        C9643c c9643cM38631d3 = C9643c.m38614e(C9648e0.m38653a(InterfaceC8056b.class, AbstractC1003l0.class)).m38629b(C9662r.m38698k(C9648e0.m38653a(InterfaceC8056b.class, Executor.class))).m38633f(C2838c.f11229a).m38631d();
        Intrinsics.checkNotNullExpressionValue(c9643cM38631d3, "build(...)");
        C9643c c9643cM38631d4 = C9643c.m38614e(C9648e0.m38653a(InterfaceC8058d.class, AbstractC1003l0.class)).m38629b(C9662r.m38698k(C9648e0.m38653a(InterfaceC8058d.class, Executor.class))).m38633f(C2839d.f11230a).m38631d();
        Intrinsics.checkNotNullExpressionValue(c9643cM38631d4, "build(...)");
        return C7220p.m30218n(c9643cM38631d, c9643cM38631d2, c9643cM38631d3, c9643cM38631d4);
    }
}
