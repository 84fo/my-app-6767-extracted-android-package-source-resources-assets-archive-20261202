package np;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lu.C7712b;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p467u2.C11580c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: np.q0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0002\u0016\u0019B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J0\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001d¨\u0006\u001f"}, m29992d2 = {"Lnp/q0;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Lav/p0;", "coroutineScope", "<init>", "(Landroid/content/Context;Lav/p0;)V", BuildConfig.FLAVOR, "sessionToken", "inquiryId", "stepName", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "componentConfigs", BuildConfig.FLAVOR, "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "c", "(Leu/b;)Ljava/lang/Object;", "a", "Lav/p0;", "Ljava/io/File;", "b", "Ljava/io/File;", "configFile", "Lnp/q0$b;", "Lnp/q0$b;", "savedData", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8961q0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final File configFile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public b savedData;

    /* JADX INFO: renamed from: np.q0$b */
    @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m29992d2 = {"Lnp/q0$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "sessionToken", "inquiryId", "stepName", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "uiComponentConfig", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "A", "()Ljava/lang/String;", "b", "c", "f", "d", "Ljava/util/List;", "g", "()Ljava/util/List;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String sessionToken;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String inquiryId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String stepName;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<UiComponentConfig> uiComponentConfig;

        /* JADX INFO: renamed from: np.q0$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                int i10 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList.add(parcel.readParcelable(b.class.getClassLoader()));
                }
                return new b(string, string2, string3, arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull String sessionToken, @NotNull String inquiryId, @NotNull String stepName, @NotNull List<? extends UiComponentConfig> uiComponentConfig) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(uiComponentConfig, "uiComponentConfig");
            this.sessionToken = sessionToken;
            this.inquiryId = inquiryId;
            this.stepName = stepName;
            this.uiComponentConfig = uiComponentConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: A, reason: from getter */
        public final String getSessionToken() {
            return this.sessionToken;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getInquiryId() {
            return this.inquiryId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getStepName() {
            return this.stepName;
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public final List<UiComponentConfig> m36703g() {
            return this.uiComponentConfig;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionToken);
            dest.writeString(this.inquiryId);
            dest.writeString(this.stepName);
            List<UiComponentConfig> list = this.uiComponentConfig;
            dest.writeInt(list.size());
            Iterator<UiComponentConfig> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
        }
    }

    /* JADX INFO: renamed from: np.q0$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.UiStepSavedStateHelper$clearSavedState$2", m26366f = "UiStepSavedStateHelper.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f34198t;

        public c(InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8961q0.this.new c(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f34198t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C8961q0.this.configFile.delete();
            C8961q0.this.savedData = null;
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: np.q0$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "<anonymous>", "(Lav/p0;)Ljava/util/List;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.UiStepSavedStateHelper$restoreComponentConfigs$2", m26366f = "UiStepSavedStateHelper.kt", m26367l = {129, 162}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super List<? extends UiComponentConfig>>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f34200t;

        /* JADX INFO: renamed from: u */
        public Object f34201u;

        /* JADX INFO: renamed from: v */
        public int f34202v;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f34204x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f34205y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ String f34206z;

        /* JADX INFO: renamed from: np.q0$d$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.UiStepSavedStateHelper$restoreComponentConfigs$2$1", m26366f = "UiStepSavedStateHelper.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34207t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C8961q0 f34208u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ b f34209v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C8961q0 c8961q0, b bVar, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f34208u = c8961q0;
                this.f34209v = bVar;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f34208u, this.f34209v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f34207t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f34208u.savedData = this.f34209v;
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: np.q0$d$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.UiStepSavedStateHelper$restoreComponentConfigs$2$restoredData$1", m26366f = "UiStepSavedStateHelper.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34210t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C8961q0 f34211u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Parcel f34212v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C8961q0 c8961q0, Parcel parcel, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f34211u = c8961q0;
                this.f34212v = parcel;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f34211u, this.f34212v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f34210t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                FileInputStream fileInputStream = new FileInputStream(this.f34211u.configFile);
                Parcel parcel = this.f34212v;
                try {
                    byte[] bArrM31848c = C7712b.m31848c(fileInputStream);
                    parcel.unmarshall(bArrM31848c, 0, bArrM31848c.length);
                    Unit unit = Unit.f28062a;
                    C7713c.m31849a(fileInputStream, null);
                    return Unit.f28062a;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(fileInputStream, th2);
                        throw th3;
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, String str2, String str3, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34204x = str;
            this.f34205y = str2;
            this.f34206z = str3;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8961q0.this.new d(this.f34204x, this.f34205y, this.f34206z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super List<? extends UiComponentConfig>> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00c5, code lost:
        
            if (p019av.C0987i.m5707g(r9, r4, r8) == r1) goto L43;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v6, types: [android.os.Parcel] */
        /* JADX WARN: Type inference failed for: r2v9 */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            b bVar;
            Object obj2;
            Object objM24843e = C5447c.m24843e();
            Parcel parcel = this.f34202v;
            try {
                try {
                    if (parcel != 0) {
                        if (parcel == 1) {
                            Parcel parcel2 = (Parcel) this.f34200t;
                            C13947o.m52701b(obj);
                            parcel = parcel2;
                        } else {
                            if (parcel != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            bVar = (b) this.f34201u;
                            C13947o.m52701b(obj);
                        }
                        return bVar.m36703g();
                    }
                    C13947o.m52701b(obj);
                    if (!C8961q0.this.configFile.exists()) {
                        return null;
                    }
                    Parcel parcelObtain = Parcel.obtain();
                    Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                    AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
                    b bVar2 = new b(C8961q0.this, parcelObtain, null);
                    this.f34200t = parcelObtain;
                    this.f34202v = 1;
                    parcel = parcelObtain;
                    if (C0987i.m5707g(abstractC1003l0M5662b, bVar2, this) == objM24843e) {
                    }
                    return objM24843e;
                    parcel.setDataPosition(0);
                    Bundle bundle = parcel.readBundle(b.class.getClassLoader());
                    b bVar3 = bundle != null ? (b) C11580c.m44976a(bundle, "data", b.class) : null;
                    parcel.recycle();
                    bVar = bVar3;
                    obj2 = parcel;
                } catch (Exception unused) {
                    parcel.recycle();
                    bVar = null;
                    obj2 = parcel;
                } catch (Throwable th2) {
                    parcel.recycle();
                    throw th2;
                }
                if (bVar != null && Intrinsics.m30301c(bVar.getSessionToken(), this.f34204x) && Intrinsics.m30301c(bVar.getInquiryId(), this.f34205y) && Intrinsics.m30301c(bVar.getStepName(), this.f34206z)) {
                    AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                    a aVar = new a(C8961q0.this, bVar, null);
                    this.f34200t = C6015l.m26378a(obj2);
                    this.f34201u = bVar;
                    this.f34202v = 2;
                }
                return null;
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: np.q0$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.UiStepSavedStateHelper$saveComponentConfigs$2", m26366f = "UiStepSavedStateHelper.kt", m26367l = {96}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f34213t;

        /* JADX INFO: renamed from: u */
        public int f34214u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ b f34216w;

        /* JADX INFO: renamed from: np.q0$e$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.UiStepSavedStateHelper$saveComponentConfigs$2$1", m26366f = "UiStepSavedStateHelper.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f34217t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C8961q0 f34218u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Bundle f34219v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C8961q0 c8961q0, Bundle bundle, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f34218u = c8961q0;
                this.f34219v = bundle;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f34218u, this.f34219v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f34217t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                FileOutputStream fileOutputStream = new FileOutputStream(this.f34218u.configFile);
                Bundle bundle = this.f34219v;
                try {
                    Parcel parcelObtain = Parcel.obtain();
                    Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                    parcelObtain.writeBundle(bundle);
                    fileOutputStream.write(parcelObtain.marshall());
                    parcelObtain.recycle();
                    Unit unit = Unit.f28062a;
                    C7713c.m31849a(fileOutputStream, null);
                    return Unit.f28062a;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(fileOutputStream, th2);
                        throw th3;
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(b bVar, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f34216w = bVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C8961q0.this.new e(this.f34216w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f34214u;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    File parentFile = C8961q0.this.configFile.getParentFile();
                    if (parentFile != null) {
                        C6005b.m26361a(parentFile.mkdirs());
                    }
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("data", this.f34216w);
                    AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
                    a aVar = new a(C8961q0.this, bundle, null);
                    this.f34213t = C6015l.m26378a(bundle);
                    this.f34214u = 1;
                    if (C0987i.m5707g(abstractC1003l0M5662b, aVar, this) == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
            } catch (Exception unused) {
            }
            return Unit.f28062a;
        }
    }

    public C8961q0(@NotNull Context applicationContext, @NotNull InterfaceC1021p0 coroutineScope) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.coroutineScope = coroutineScope;
        this.configFile = new File(new File(applicationContext.getFilesDir(), ".com.withpersona.sdk2.inquiry"), "ui_step_config");
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final Object m36697c(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM5707g = C0987i.m5707g(C0979g1.m5663c(), new c(null), interfaceC4681b);
        return objM5707g == C5447c.m24843e() ? objM5707g : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final Object m36698d(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull InterfaceC4681b<? super List<? extends UiComponentConfig>> interfaceC4681b) {
        return C0987i.m5707g(C0979g1.m5661a(), new d(str, str2, str3, null), interfaceC4681b);
    }

    /* JADX INFO: renamed from: e */
    public final void m36699e(@NotNull String sessionToken, @NotNull String inquiryId, @NotNull String stepName, @Nullable List<? extends UiComponentConfig> componentConfigs) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        if (!Intrinsics.m30301c(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            throw new IllegalArgumentException("saveComponentConfigs must be called on the main thread.");
        }
        if (componentConfigs == null) {
            return;
        }
        b bVar = this.savedData;
        if (Intrinsics.m30301c(bVar != null ? bVar.getSessionToken() : null, sessionToken)) {
            b bVar2 = this.savedData;
            if (Intrinsics.m30301c(bVar2 != null ? bVar2.getInquiryId() : null, inquiryId)) {
                b bVar3 = this.savedData;
                if (Intrinsics.m30301c(bVar3 != null ? bVar3.getStepName() : null, stepName)) {
                    return;
                }
            }
        }
        b bVar4 = new b(sessionToken, inquiryId, stepName, componentConfigs);
        this.savedData = bVar4;
        C0997k.m5804d(this.coroutineScope, null, null, new e(bVar4, null), 3, null);
    }
}
