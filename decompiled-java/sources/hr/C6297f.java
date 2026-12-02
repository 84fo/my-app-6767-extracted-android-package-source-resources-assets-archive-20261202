package hr;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import lv.C7726b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p261l2.C7418b;
import p292mb.C7989b;
import p292mb.C7996f;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hr.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Landroid/content/Context;", "context", "Lhr/b;", "a", "(Landroid/content/Context;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;)Z", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6297f {

    /* JADX INFO: renamed from: hr.f$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.shared.inquiry_session.GpsUtilsKt", m26366f = "GpsUtils.kt", m26367l = {25}, m26368m = "getLocationAndPrecision")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f23996t;

        /* JADX INFO: renamed from: u */
        public Object f23997u;

        /* JADX INFO: renamed from: v */
        public int f23998v;

        /* JADX INFO: renamed from: w */
        public int f23999w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f24000x;

        /* JADX INFO: renamed from: y */
        public int f24001y;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f24000x = obj;
            this.f24001y |= Integer.MIN_VALUE;
            return C6297f.m27213a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:12:0x0032, B:32:0x008a, B:34:0x0090, B:40:0x009d, B:36:0x0095, B:17:0x004a, B:21:0x0056, B:28:0x0066), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0095 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:12:0x0032, B:32:0x008a, B:34:0x0090, B:40:0x009d, B:36:0x0095, B:17:0x004a, B:21:0x0056, B:28:0x0066), top: B:44:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final Object m27213a(@NotNull Context context, @NotNull InterfaceC4681b<? super GpsData> interfaceC4681b) {
        a aVar;
        int i10;
        int i11;
        int i12;
        int i13;
        Location location;
        EnumC6294c enumC6294c;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i14 = aVar.f24001y;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                aVar.f24001y = i14 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object objM31892a = aVar.f24000x;
        Object objM24843e = C5447c.m24843e();
        int i15 = aVar.f24001y;
        try {
            if (i15 == 0) {
                C13947o.m52701b(objM31892a);
                C7989b c7989bM32637a = C7996f.m32637a(context);
                Intrinsics.checkNotNullExpressionValue(c7989bM32637a, "getFusedLocationProviderClient(...)");
                i10 = C7418b.m30981a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 ? 1 : 0;
                i11 = C7418b.m30981a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? 1 : 0;
                if (i10 == 0 && i11 == 0) {
                    location = null;
                } else {
                    Task lastLocation = c7989bM32637a.getLastLocation();
                    Intrinsics.checkNotNullExpressionValue(lastLocation, "getLastLocation(...)");
                    aVar.f23996t = C6015l.m26378a(context);
                    aVar.f23997u = C6015l.m26378a(c7989bM32637a);
                    aVar.f23998v = i10;
                    aVar.f23999w = i11;
                    aVar.f24001y = 1;
                    objM31892a = C7726b.m31892a(lastLocation, aVar);
                    if (objM31892a == objM24843e) {
                        return objM24843e;
                    }
                    i12 = i10;
                    i13 = i11;
                }
                if (i10 != 0) {
                    enumC6294c = EnumC6294c.PRECISE;
                } else if (i11 != 0) {
                    enumC6294c = EnumC6294c.ROUGH;
                } else {
                    enumC6294c = null;
                }
                if (location != null && enumC6294c != null) {
                    return new GpsData(location, enumC6294c);
                }
                return null;
            }
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i13 = aVar.f23999w;
            i12 = aVar.f23998v;
            C13947o.m52701b(objM31892a);
            location = (Location) objM31892a;
            i11 = i13;
            i10 = i12;
            if (i10 != 0) {
                enumC6294c = EnumC6294c.PRECISE;
            } else if (i11 != 0) {
                enumC6294c = EnumC6294c.ROUGH;
            } else {
                enumC6294c = null;
            }
            if (location != null) {
                return new GpsData(location, enumC6294c);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m27214b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("location");
        Intrinsics.m30302d(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        return ((LocationManager) systemService).isProviderEnabled("gps");
    }
}
