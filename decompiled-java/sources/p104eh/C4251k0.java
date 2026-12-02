package p104eh;

import android.annotation.SuppressLint;
import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p173hf.C6187e;
import p634zt.C13944l;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;

/* JADX INFO: renamed from: eh.k0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Leh/k0;", "Leh/r;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "c", "()Z", "enabled", BuildConfig.FLAVOR, "a", "(Z)V", BuildConfig.FLAVOR, "Leh/e0;", "consent", "b", "(Ljava/util/Map;)V", "Landroid/content/Context;", "appContext", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
@SuppressLint({"MissingPermission"})
public final class C4251k0 implements InterfaceC4264r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* JADX INFO: renamed from: eh.k0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17474a;

        static {
            int[] iArr = new int[EnumC4239e0.values().length];
            try {
                iArr[EnumC4239e0.ANALYTICS_STORAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4239e0.AD_STORAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4239e0.AD_USER_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC4239e0.AD_PERSONALIZATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f17474a = iArr;
        }
    }

    public C4251k0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext != null ? applicationContext : context;
    }

    @Override // p104eh.InterfaceC4264r
    /* JADX INFO: renamed from: a */
    public void mo20913a(boolean enabled) {
        FirebaseAnalytics.getInstance(this.appContext).m14740a(enabled);
    }

    @Override // p104eh.InterfaceC4264r
    /* JADX INFO: renamed from: b */
    public void mo20914b(@NotNull Map<EnumC4239e0, Boolean> consent) {
        FirebaseAnalytics.EnumC2841b enumC2841b;
        Intrinsics.checkNotNullParameter(consent, "consent");
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(this.appContext);
        Set<Map.Entry<EnumC4239e0, Boolean>> setEntrySet = consent.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            EnumC4239e0 enumC4239e0 = (EnumC4239e0) entry.getKey();
            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
            int i10 = a.f17474a[enumC4239e0.ordinal()];
            if (i10 == 1) {
                enumC2841b = FirebaseAnalytics.EnumC2841b.ANALYTICS_STORAGE;
            } else if (i10 == 2) {
                enumC2841b = FirebaseAnalytics.EnumC2841b.AD_STORAGE;
            } else if (i10 == 3) {
                enumC2841b = FirebaseAnalytics.EnumC2841b.AD_USER_DATA;
            } else {
                if (i10 != 4) {
                    throw new C13944l();
                }
                enumC2841b = FirebaseAnalytics.EnumC2841b.AD_PERSONALIZATION;
            }
            Pair pairM52708a = C13951s.m52708a(enumC2841b, zBooleanValue ? FirebaseAnalytics.EnumC2840a.GRANTED : FirebaseAnalytics.EnumC2840a.DENIED);
            linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
        }
        firebaseAnalytics.m14741b(linkedHashMap);
    }

    @Override // p104eh.InterfaceC4264r
    /* JADX INFO: renamed from: c */
    public boolean mo20915c() {
        List<C6187e> listM26814k = C6187e.m26814k(this.appContext);
        Intrinsics.checkNotNullExpressionValue(listM26814k, "getApps(...)");
        return !listM26814k.isEmpty();
    }
}
