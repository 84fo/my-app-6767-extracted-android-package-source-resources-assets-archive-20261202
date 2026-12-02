package p368pq;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorException;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.NetworkCallResult;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.network.upload.UploadResponse;
import com.withpersona.sdk2.inquiry.network.upload.UploadService;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.File;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import mv.AbstractC8399g0;
import mv.C8389b0;
import mv.C8391c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3911c0;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p396qq.C10354c;
import p445sw.C11157x;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: pq.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u001a\b\u0007\u0018\u0000 /2\u00020\u0001:\u0004#(/,B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J(\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R6\u0010*\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00120&j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0012`'0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, m29992d2 = {"Lpq/a;", BuildConfig.FLAVOR, "Landroidx/lifecycle/l0;", "savedStateHandle", "Lcom/withpersona/sdk2/inquiry/network/upload/UploadService;", "uploadService", "Lav/p0;", "coroutineScope", "<init>", "(Landroidx/lifecycle/l0;Lcom/withpersona/sdk2/inquiry/network/upload/UploadService;Lav/p0;)V", BuildConfig.FLAVOR, "absoluteFilePath", "fileUploadUrl", BuildConfig.FLAVOR, "j", "(Ljava/lang/String;Ljava/lang/String;)V", "f", "()V", "Lpq/a$e;", "i", "(Ljava/lang/String;Ljava/lang/String;Leu/b;)Ljava/lang/Object;", "Lpq/a$c;", BuildConfig.FLAVOR, "allowRetry", "k", "(Ljava/lang/String;Ljava/lang/String;ZLeu/b;)Ljava/lang/Object;", "pq/a$f", "g", "()Lpq/a$f;", "Lcom/withpersona/sdk2/inquiry/network/upload/UploadResponse;", "Lpq/a$d;", "h", "(Lcom/withpersona/sdk2/inquiry/network/upload/UploadResponse;)Lpq/a$d;", "a", "Lcom/withpersona/sdk2/inquiry/network/upload/UploadService;", "b", "Lav/p0;", "Ldv/c0;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "c", "Ldv/c0;", "uploadTasks", "Lkv/a;", "d", "Lkv/a;", "mutex", "e", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10102a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final UploadService uploadService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3911c0<HashMap<c, e>> uploadTasks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a mutex;

    /* JADX INFO: renamed from: pq.a$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.directFileUploader.DirectFileUploader$1", m26366f = "DirectFileUploader.kt", m26367l = {119, 220}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ C10102a f37933A;

        /* JADX INFO: renamed from: t */
        public Object f37934t;

        /* JADX INFO: renamed from: u */
        public Object f37935u;

        /* JADX INFO: renamed from: v */
        public Object f37936v;

        /* JADX INFO: renamed from: w */
        public Object f37937w;

        /* JADX INFO: renamed from: x */
        public int f37938x;

        /* JADX INFO: renamed from: y */
        public int f37939y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ HashMap<c, e> f37940z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(HashMap<c, e> map, C10102a c10102a, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f37940z = map;
            this.f37933A = c10102a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new a(this.f37940z, this.f37933A, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004c  */
        /* JADX WARN: Code duplicated, block: B:15:0x005f  */
        /* JADX WARN: Code duplicated, block: B:18:0x007e  */
        /* JADX WARN: Code duplicated, block: B:23:0x009c  */
        /* JADX WARN: Code duplicated, block: B:34:0x009b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:36:0x0081 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x009c -> B:31:0x009d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r9.f37939y
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L38
                if (r1 == r3) goto L2c
                if (r1 != r2) goto L24
                java.lang.Object r1 = r9.f37937w
                pq.a r1 = (p368pq.C10102a) r1
                java.lang.Object r5 = r9.f37936v
                kv.a r5 = (p257kv.InterfaceC7383a) r5
                java.lang.Object r6 = r9.f37935u
                pq.a$e r6 = (p368pq.C10102a.e) r6
                java.lang.Object r7 = r9.f37934t
                java.util.Iterator r7 = (java.util.Iterator) r7
                p634zt.C13947o.m52701b(r10)
                goto L9d
            L24:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L2c:
                java.lang.Object r1 = r9.f37935u
                pq.a$e r1 = (p368pq.C10102a.e) r1
                java.lang.Object r1 = r9.f37934t
                java.util.Iterator r1 = (java.util.Iterator) r1
                p634zt.C13947o.m52701b(r10)
                goto L7f
            L38:
                p634zt.C13947o.m52701b(r10)
                java.util.HashMap<pq.a$c, pq.a$e> r10 = r9.f37940z
                java.util.Collection r10 = r10.values()
                java.util.Iterator r10 = r10.iterator()
                r7 = r10
            L46:
                boolean r10 = r7.hasNext()
                if (r10 == 0) goto Lbd
                java.lang.Object r10 = r7.next()
                java.lang.String r1 = "next(...)"
                p638kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r1)
                r6 = r10
                pq.a$e r6 = (p368pq.C10102a.e) r6
                zt.n r10 = r6.m40325i()
                r1 = 0
                if (r10 != 0) goto L81
                pq.a r10 = r9.f37933A
                java.lang.String r5 = r6.getAbsoluteFilePath()
                java.lang.String r8 = r6.getFileUploadUrl()
                r9.f37934t = r7
                java.lang.Object r6 = gu.C6015l.m26378a(r6)
                r9.f37935u = r6
                r9.f37936v = r4
                r9.f37937w = r4
                r9.f37939y = r3
                java.lang.Object r10 = p368pq.C10102a.m40301e(r10, r5, r8, r1, r9)
                if (r10 != r0) goto L7e
                goto L9b
            L7e:
                r1 = r7
            L7f:
                r7 = r1
                goto L46
            L81:
                pq.a r10 = r9.f37933A
                kv.a r5 = p368pq.C10102a.m40297a(r10)
                pq.a r10 = r9.f37933A
                r9.f37934t = r7
                r9.f37935u = r6
                r9.f37936v = r5
                r9.f37937w = r10
                r9.f37938x = r1
                r9.f37939y = r2
                java.lang.Object r1 = r5.mo221d(r4, r9)
                if (r1 != r0) goto L9c
            L9b:
                return r0
            L9c:
                r1 = r10
            L9d:
                dv.c0 r10 = p368pq.C10102a.m40299c(r1)     // Catch: java.lang.Throwable -> Lb8
                java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Throwable -> Lb8
                java.util.Map r10 = (java.util.Map) r10     // Catch: java.lang.Throwable -> Lb8
                java.lang.String r1 = r6.getAbsoluteFilePath()     // Catch: java.lang.Throwable -> Lb8
                pq.a$c r1 = p368pq.C10102a.c.m40308a(r1)     // Catch: java.lang.Throwable -> Lb8
                r10.put(r1, r6)     // Catch: java.lang.Throwable -> Lb8
                kotlin.Unit r10 = p638kotlin.Unit.f28062a     // Catch: java.lang.Throwable -> Lb8
                r5.mo223f(r4)
                goto L46
            Lb8:
                r10 = move-exception
                r5.mo223f(r4)
                throw r10
            Lbd:
                kotlin.Unit r10 = p638kotlin.Unit.f28062a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: p368pq.C10102a.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: pq.a$c */
    @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001a"}, m29992d2 = {"Lpq/a$c;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "filePath", "f", "(Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "g", "(Ljava/lang/String;)I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "n", "(Ljava/lang/String;Landroid/os/Parcel;I)V", "k", "j", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "i", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getFilePath", "()Ljava/lang/String;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String filePath;

        /* JADX INFO: renamed from: pq.a$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<c> {
            /* JADX INFO: renamed from: a */
            public final String m40316a(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return c.m40309f(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c[] newArray(int i10) {
                return new c[i10];
            }

            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ c createFromParcel(Parcel parcel) {
                return c.m40308a(m40316a(parcel));
            }
        }

        public /* synthetic */ c(String str) {
            this.filePath = str;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ c m40308a(String str) {
            return new c(str);
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public static String m40309f(@NotNull String filePath) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            return filePath;
        }

        /* JADX INFO: renamed from: g */
        public static final int m40310g(String str) {
            return 0;
        }

        /* JADX INFO: renamed from: i */
        public static boolean m40311i(String str, Object obj) {
            return (obj instanceof c) && Intrinsics.m30301c(str, ((c) obj).getFilePath());
        }

        /* JADX INFO: renamed from: j */
        public static int m40312j(String str) {
            return str.hashCode();
        }

        /* JADX INFO: renamed from: k */
        public static String m40313k(String str) {
            return "FilePath(filePath=" + str + ")";
        }

        /* JADX INFO: renamed from: n */
        public static final void m40314n(String str, @NotNull Parcel dest, int i10) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return m40310g(this.filePath);
        }

        public boolean equals(Object obj) {
            return m40311i(this.filePath, obj);
        }

        public int hashCode() {
            return m40312j(this.filePath);
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final /* synthetic */ String getFilePath() {
            return this.filePath;
        }

        public String toString() {
            return m40313k(this.filePath);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int i10) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            m40314n(this.filePath, dest, i10);
        }
    }

    /* JADX INFO: renamed from: pq.a$d, reason: from toString */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m29992d2 = {"Lpq/a$d;", "Ljava/io/Serializable;", BuildConfig.FLAVOR, "fileKey", "fileName", BuildConfig.FLAVOR, "fileEncrypted", "fileContentType", BuildConfig.FLAVOR, "fileByteSize", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;J)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "d", "Z", "getFileEncrypted", "()Z", "e", "J", "()J", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class UploadResult implements Serializable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fileKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fileName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean fileEncrypted;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fileContentType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final long fileByteSize;

        public UploadResult(@NotNull String fileKey, @NotNull String fileName, boolean z10, @NotNull String fileContentType, long j10) {
            Intrinsics.checkNotNullParameter(fileKey, "fileKey");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(fileContentType, "fileContentType");
            this.fileKey = fileKey;
            this.fileName = fileName;
            this.fileEncrypted = z10;
            this.fileContentType = fileContentType;
            this.fileByteSize = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getFileByteSize() {
            return this.fileByteSize;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFileContentType() {
            return this.fileContentType;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getFileKey() {
            return this.fileKey;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getFileName() {
            return this.fileName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UploadResult)) {
                return false;
            }
            UploadResult uploadResult = (UploadResult) other;
            return Intrinsics.m30301c(this.fileKey, uploadResult.fileKey) && Intrinsics.m30301c(this.fileName, uploadResult.fileName) && this.fileEncrypted == uploadResult.fileEncrypted && Intrinsics.m30301c(this.fileContentType, uploadResult.fileContentType) && this.fileByteSize == uploadResult.fileByteSize;
        }

        public int hashCode() {
            return (((((((this.fileKey.hashCode() * 31) + this.fileName.hashCode()) * 31) + Boolean.hashCode(this.fileEncrypted)) * 31) + this.fileContentType.hashCode()) * 31) + Long.hashCode(this.fileByteSize);
        }

        @NotNull
        public String toString() {
            return "UploadResult(fileKey=" + this.fileKey + ", fileName=" + this.fileName + ", fileEncrypted=" + this.fileEncrypted + ", fileContentType=" + this.fileContentType + ", fileByteSize=" + this.fileByteSize + ")";
        }
    }

    /* JADX INFO: renamed from: pq.a$e */
    @Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010*\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\"\u0010#\u0012\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, m29992d2 = {"Lpq/a$e;", "Landroid/os/Parcelable;", "Lpq/a$c;", "absoluteFilePath", BuildConfig.FLAVOR, "fileUploadUrl", "Lzt/n;", "Lpq/a$d;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzt/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "g", "c", "Lzt/n;", "i", "()Lzt/n;", "k", "(Lzt/n;)V", "Lav/d2;", "d", "Lav/d2;", "getJob", "()Lav/d2;", "j", "(Lav/d2;)V", "getJob$annotations", "()V", "job", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String absoluteFilePath;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String fileUploadUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @Nullable
        public C13946n<UploadResult> result;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        @Nullable
        public InterfaceC0965d2 job;

        /* JADX INFO: renamed from: pq.a$e$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final e createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new e(c.CREATOR.createFromParcel(parcel).getFilePath(), parcel.readString(), (C13946n) parcel.readSerializable(), null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        /* JADX INFO: renamed from: pq.a$e$b */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.directFileUploader.DirectFileUploader$UploadTask", m26366f = "DirectFileUploader.kt", m26367l = {79}, m26368m = "await-IoAF18A")
        public static final class b extends AbstractC6007d {

            /* JADX INFO: renamed from: t */
            public /* synthetic */ Object f37951t;

            /* JADX INFO: renamed from: v */
            public int f37953v;

            public b(InterfaceC4681b<? super b> interfaceC4681b) {
                super(interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.f37951t = obj;
                this.f37953v |= Integer.MIN_VALUE;
                Object objM40322a = e.this.m40322a(this);
                return objM40322a == C5447c.m24843e() ? objM40322a : C13946n.m52690a(objM40322a);
            }
        }

        public /* synthetic */ e(String str, String str2, C13946n c13946n, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, c13946n);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Nullable
        /* JADX INFO: renamed from: a */
        public final Object m40322a(@NotNull InterfaceC4681b<? super C13946n<UploadResult>> interfaceC4681b) {
            b bVar;
            if (interfaceC4681b instanceof b) {
                bVar = (b) interfaceC4681b;
                int i10 = bVar.f37953v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f37953v = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(interfaceC4681b);
                }
            } else {
                bVar = new b(interfaceC4681b);
            }
            Object obj = bVar.f37951t;
            Object objM24843e = C5447c.m24843e();
            int i11 = bVar.f37953v;
            if (i11 == 0) {
                C13947o.m52701b(obj);
                InterfaceC0965d2 interfaceC0965d2 = this.job;
                if (interfaceC0965d2 != null) {
                    bVar.f37953v = 1;
                    if (interfaceC0965d2.mo5620z(bVar) == objM24843e) {
                        return objM24843e;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C13946n<UploadResult> c13946n = this.result;
            if (c13946n != null) {
                return c13946n.getValue();
            }
            C13946n.Companion companion = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new IllegalStateException("Result was null.")));
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getAbsoluteFilePath() {
            return this.absoluteFilePath;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getFileUploadUrl() {
            return this.fileUploadUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: i */
        public final C13946n<UploadResult> m40325i() {
            return this.result;
        }

        /* JADX INFO: renamed from: j */
        public final void m40326j(@Nullable InterfaceC0965d2 interfaceC0965d2) {
            this.job = interfaceC0965d2;
        }

        /* JADX INFO: renamed from: k */
        public final void m40327k(@Nullable C13946n<UploadResult> c13946n) {
            this.result = c13946n;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            c.m40314n(this.absoluteFilePath, dest, flags);
            dest.writeString(this.fileUploadUrl);
            dest.writeSerializable(this.result);
        }

        public e(String absoluteFilePath, String fileUploadUrl, C13946n<UploadResult> c13946n) {
            Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
            Intrinsics.checkNotNullParameter(fileUploadUrl, "fileUploadUrl");
            this.absoluteFilePath = absoluteFilePath;
            this.fileUploadUrl = fileUploadUrl;
            this.result = c13946n;
        }

        public /* synthetic */ e(String str, String str2, C13946n c13946n, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i10 & 4) != 0 ? null : c13946n, null);
        }
    }

    /* JADX INFO: renamed from: pq.a$f */
    @Metadata(m29991d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003`\u0004J%\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"pq/a$f", "Ljava/util/LinkedHashMap;", "Lpq/a$c;", "Lpq/a$e;", "Lkotlin/collections/LinkedHashMap;", BuildConfig.FLAVOR, "eldest", BuildConfig.FLAVOR, "removeEldestEntry", "(Ljava/util/Map$Entry;)Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class f extends LinkedHashMap<c, e> {
        /* JADX INFO: renamed from: a */
        public /* bridge */ boolean m40330a(String str) {
            return super.containsKey(c.m40308a(str));
        }

        /* JADX INFO: renamed from: b */
        public /* bridge */ boolean m40331b(e eVar) {
            return super.containsValue(eVar);
        }

        /* JADX INFO: renamed from: c */
        public /* bridge */ e m40332c(String str) {
            return (e) super.get(c.m40308a(str));
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof c) {
                return m40330a(((c) obj).getFilePath());
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof e) {
                return m40331b((e) obj);
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public /* bridge */ Set<Map.Entry<c, e>> m40333e() {
            return super.entrySet();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<Map.Entry<c, e>> entrySet() {
            return m40333e();
        }

        /* JADX INFO: renamed from: f */
        public /* bridge */ Set<c> m40334f() {
            return super.keySet();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof c) {
                return m40332c(((c) obj).getFilePath());
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof c) ? obj2 : m40335i(((c) obj).getFilePath(), (e) obj2);
        }

        /* JADX INFO: renamed from: i */
        public /* bridge */ e m40335i(String str, e eVar) {
            return (e) super.getOrDefault(c.m40308a(str), eVar);
        }

        /* JADX INFO: renamed from: k */
        public /* bridge */ int m40336k() {
            return super.size();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Set<c> keySet() {
            return m40334f();
        }

        /* JADX INFO: renamed from: l */
        public /* bridge */ Collection<e> m40337l() {
            return super.values();
        }

        /* JADX INFO: renamed from: o */
        public /* bridge */ boolean m40338o(String str, e eVar) {
            return super.remove(c.m40308a(str), eVar);
        }

        /* JADX INFO: renamed from: p */
        public /* bridge */ e m40339p(String str) {
            return (e) super.remove(c.m40308a(str));
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof c) {
                return m40339p(((c) obj).getFilePath());
            }
            return null;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<c, e> eldest) {
            return size() > 100;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ int size() {
            return m40336k();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final /* bridge */ Collection<e> values() {
            return m40337l();
        }

        @Override // java.util.HashMap, java.util.Map
        public final /* bridge */ boolean remove(Object obj, Object obj2) {
            if ((obj instanceof c) && (obj2 instanceof e)) {
                return m40338o(((c) obj).getFilePath(), (e) obj2);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: pq.a$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.directFileUploader.DirectFileUploader$uploadImageAsync$1", m26366f = "DirectFileUploader.kt", m26367l = {135}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f37954t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f37956v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f37957w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f37956v = str;
            this.f37957w = str2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10102a.this.new g(this.f37956v, this.f37957w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f37954t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C10102a c10102a = C10102a.this;
                String strM40309f = c.m40309f(this.f37956v);
                String str = this.f37957w;
                this.f37954t = 1;
                if (c10102a.m40307k(strM40309f, str, false, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: pq.a$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.directFileUploader.DirectFileUploader", m26366f = "DirectFileUploader.kt", m26367l = {220}, m26368m = "uploadImageInternal-XenoRnc")
    public static final class h extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public int f37958A;

        /* JADX INFO: renamed from: t */
        public Object f37959t;

        /* JADX INFO: renamed from: u */
        public Object f37960u;

        /* JADX INFO: renamed from: v */
        public Object f37961v;

        /* JADX INFO: renamed from: w */
        public boolean f37962w;

        /* JADX INFO: renamed from: x */
        public int f37963x;

        /* JADX INFO: renamed from: y */
        public /* synthetic */ Object f37964y;

        public h(InterfaceC4681b<? super h> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37964y = obj;
            this.f37958A |= Integer.MIN_VALUE;
            return C10102a.this.m40307k(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: pq.a$i */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.directFileUploader.DirectFileUploader$uploadImageInternal$2$1", m26366f = "DirectFileUploader.kt", m26367l = {174}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f37966t;

        /* JADX INFO: renamed from: u */
        public Object f37967u;

        /* JADX INFO: renamed from: v */
        public int f37968v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ String f37969w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C10102a f37970x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ String f37971y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ e f37972z;

        /* JADX INFO: renamed from: pq.a$i$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lsw/x;", "Lcom/withpersona/sdk2/inquiry/network/upload/UploadResponse;", "<anonymous>", "()Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.directFileUploader.DirectFileUploader$uploadImageInternal$2$1$1", m26366f = "DirectFileUploader.kt", m26367l = {176}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function1<InterfaceC4681b<? super C11157x<UploadResponse>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f37973t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C10102a f37974u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f37975v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ File f37976w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ AbstractC8399g0 f37977x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C10102a c10102a, String str, File file, AbstractC8399g0 abstractC8399g0, InterfaceC4681b<? super a> interfaceC4681b) {
                super(1, interfaceC4681b);
                this.f37974u = c10102a;
                this.f37975v = str;
                this.f37976w = file;
                this.f37977x = abstractC8399g0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f37974u, this.f37975v, this.f37976w, this.f37977x, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f37973t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                UploadService uploadService = this.f37974u.uploadService;
                String str = this.f37975v;
                C8391c0.c cVarM34242c = C8391c0.c.INSTANCE.m34242c("file", this.f37976w.getName(), this.f37977x);
                this.f37973t = 1;
                Object objUpload = uploadService.upload(str, cVarM34242c, this);
                return objUpload == objM24843e ? objM24843e : objUpload;
            }

            @Override // p638kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC4681b<? super C11157x<UploadResponse>> interfaceC4681b) {
                return ((a) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, C10102a c10102a, String str2, e eVar, InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f37969w = str;
            this.f37970x = c10102a;
            this.f37971y = str2;
            this.f37972z = eVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new i(this.f37969w, this.f37970x, this.f37971y, this.f37972z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f37968v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                File file = new File(this.f37969w);
                AbstractC8399g0 abstractC8399g0M34414b = AbstractC8399g0.INSTANCE.m34414b(file, C8389b0.INSTANCE.m34190b("image/jpeg"));
                a aVar = new a(this.f37970x, this.f37971y, file, abstractC8399g0M34414b, null);
                this.f37966t = C6015l.m26378a(file);
                this.f37967u = C6015l.m26378a(abstractC8399g0M34414b);
                this.f37968v = 1;
                obj = NetworkUtilsKt.enqueueRetriableRequestWithRetry(aVar, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            NetworkCallResult networkCallResult = (NetworkCallResult) obj;
            C10102a c10102a = this.f37970x;
            e eVar = this.f37972z;
            if (networkCallResult instanceof NetworkCallResult.Success) {
                UploadResponse uploadResponse = (UploadResponse) ((NetworkCallResult.Success) networkCallResult).getResponse();
                UploadResult uploadResultM40304h = uploadResponse != null ? c10102a.m40304h(uploadResponse) : null;
                if (uploadResultM40304h == null) {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    eVar.m40327k(C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(new C10354c.c()))));
                } else {
                    eVar.m40327k(C13946n.m52690a(C13946n.m52691b(uploadResultM40304h)));
                }
            }
            e eVar2 = this.f37972z;
            if (networkCallResult instanceof NetworkCallResult.Failure) {
                InternalErrorInfo.NetworkErrorInfo networkErrorInfo = ((NetworkCallResult.Failure) networkCallResult).getNetworkErrorInfo();
                C13946n.Companion companion2 = C13946n.INSTANCE;
                eVar2.m40327k(C13946n.m52690a(C13946n.m52691b(C13947o.m52700a(new InternalErrorException(networkErrorInfo)))));
            }
            return Unit.f28062a;
        }
    }

    public C10102a(@NotNull C0703l0 savedStateHandle, @NotNull UploadService uploadService, @NotNull InterfaceC1021p0 coroutineScope) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(uploadService, "uploadService");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.uploadService = uploadService;
        this.coroutineScope = coroutineScope;
        InterfaceC3911c0<HashMap<c, e>> interfaceC3911c0M3693e = savedStateHandle.m3693e("com.withpersona.sdk2.inquiry.selfie.directFileUploader.DirectFileUploader.UPLOAD_TASKS", m40303g());
        this.uploadTasks = interfaceC3911c0M3693e;
        this.mutex = C7389g.m30891b(false, 1, null);
        HashMap<c, e> value = interfaceC3911c0M3693e.getValue();
        interfaceC3911c0M3693e.setValue(m40303g());
        C0997k.m5804d(coroutineScope, null, null, new a(value, this, null), 3, null);
    }

    /* JADX INFO: renamed from: f */
    public final void m40302f() {
        C1025q0.m5916f(this.coroutineScope, null, 1, null);
    }

    /* JADX INFO: renamed from: g */
    public final f m40303g() {
        return new f();
    }

    /* JADX INFO: renamed from: h */
    public final UploadResult m40304h(UploadResponse uploadResponse) {
        String fileName;
        Boolean fileEncrypted;
        Long fileByteSize;
        String fileKey = uploadResponse.getFileKey();
        if (fileKey != null && (fileName = uploadResponse.getFileName()) != null && (fileEncrypted = uploadResponse.getFileEncrypted()) != null) {
            boolean zBooleanValue = fileEncrypted.booleanValue();
            String fileContentType = uploadResponse.getFileContentType();
            if (fileContentType == null || (fileByteSize = uploadResponse.getFileByteSize()) == null) {
                return null;
            }
            return new UploadResult(fileKey, fileName, zBooleanValue, fileContentType, fileByteSize.longValue());
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public final Object m40305i(@NotNull String str, @NotNull String str2, @NotNull InterfaceC4681b<? super e> interfaceC4681b) {
        return m40307k(c.m40309f(str), str2, true, interfaceC4681b);
    }

    /* JADX INFO: renamed from: j */
    public final void m40306j(@NotNull String absoluteFilePath, @NotNull String fileUploadUrl) {
        Intrinsics.checkNotNullParameter(absoluteFilePath, "absoluteFilePath");
        Intrinsics.checkNotNullParameter(fileUploadUrl, "fileUploadUrl");
        C0997k.m5804d(this.coroutineScope, null, null, new g(absoluteFilePath, fileUploadUrl, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: k */
    public final Object m40307k(String str, String str2, boolean z10, InterfaceC4681b<? super e> interfaceC4681b) {
        h hVar;
        InterfaceC7383a interfaceC7383a;
        String str3;
        boolean z11;
        String str4;
        C13946n<UploadResult> c13946nM40325i;
        if (interfaceC4681b instanceof h) {
            hVar = (h) interfaceC4681b;
            int i10 = hVar.f37958A;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f37958A = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC4681b);
            }
        } else {
            hVar = new h(interfaceC4681b);
        }
        Object obj = hVar.f37964y;
        Object objM24843e = C5447c.m24843e();
        int i11 = hVar.f37958A;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            interfaceC7383a = this.mutex;
            hVar.f37959t = str;
            str3 = str2;
            hVar.f37960u = str3;
            hVar.f37961v = interfaceC7383a;
            z11 = z10;
            hVar.f37962w = z11;
            hVar.f37963x = 0;
            hVar.f37958A = 1;
            if (interfaceC7383a.mo221d(null, hVar) == objM24843e) {
                return objM24843e;
            }
            str4 = str;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z12 = hVar.f37962w;
            interfaceC7383a = (InterfaceC7383a) hVar.f37961v;
            str3 = (String) hVar.f37960u;
            str4 = (String) hVar.f37959t;
            C13947o.m52701b(obj);
            z11 = z12;
        }
        InterfaceC7383a interfaceC7383a2 = interfaceC7383a;
        String str5 = str3;
        try {
            e eVar = this.uploadTasks.getValue().get(c.m40308a(str4));
            if (eVar != null && (!z11 || (c13946nM40325i = eVar.m40325i()) == null || !C13946n.m52696g(c13946nM40325i.getValue()))) {
                return eVar;
            }
            e eVar2 = new e(str4, str5, null, 4, null);
            eVar2.m40326j(C0997k.m5804d(this.coroutineScope, null, null, new i(str4, this, str5, eVar2, null), 3, null));
            this.uploadTasks.getValue().put(c.m40308a(eVar2.getAbsoluteFilePath()), eVar2);
            return eVar2;
        } finally {
            interfaceC7383a2.mo223f(null);
        }
    }
}
