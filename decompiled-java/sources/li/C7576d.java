package li;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import gm.C5961t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p489uu.AbstractC11917d;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: li.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001a¨\u0006\u001c"}, m29992d2 = {"Lli/d;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "e", "(Landroid/content/Context;)Z", BuildConfig.FLAVOR, "g", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "btid", "f", "(Landroid/content/Context;J)V", BuildConfig.FLAVOR, "a", "(Landroid/content/Context;)Ljava/lang/String;", BuildConfig.FLAVOR, "c", "()I", "d", "()Z", "b", "(Landroid/content/Context;)I", "I", "cachedPercent", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7576d {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C7576d f28895a = new C7576d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static volatile int cachedPercent = -1;

    /* JADX INFO: renamed from: e */
    public static final boolean m31404e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C7576d c7576d = f28895a;
        return c7576d.m31410d() && c7576d.m31408b(context) < c7576d.m31409c();
    }

    /* JADX INFO: renamed from: f */
    public static final void m31405f(@NotNull Context context, long btid) {
        Intrinsics.checkNotNullParameter(context, "context");
        C7576d c7576d = f28895a;
        if (c7576d.m31410d()) {
            C5961t.f23095a.m26239q(btid, c7576d.m31408b(context), c7576d.m31407a(context));
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m31406g(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C7576d c7576d = f28895a;
        if (c7576d.m31410d()) {
            C5961t.f23095a.m26240r(c7576d.m31408b(context), c7576d.m31407a(context));
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m31407a(Context context) {
        int iM31408b = m31408b(context);
        int iM31409c = m31409c();
        if (iM31408b < iM31409c) {
            return "treatment";
        }
        return iM31408b < iM31409c * 2 ? "control" : PayloadNotificationChannel.SOUND_NONE;
    }

    /* JADX INFO: renamed from: b */
    public final int m31408b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("pgs_experiment", 0);
        int i10 = sharedPreferences.getInt("bucket", -1);
        if (i10 != -1) {
            return i10;
        }
        int iM30420o = C7285d.m30420o(C7285d.m30422q(0, 100), AbstractC11917d.INSTANCE);
        Intrinsics.checkNotNull(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("bucket", iM30420o);
        editorEdit.apply();
        return iM30420o;
    }

    /* JADX INFO: renamed from: c */
    public final int m31409c() {
        if (cachedPercent >= 0) {
            return cachedPercent;
        }
        int iMo7326k3 = C1336h.m7066a().mo7326k3();
        if (iMo7326k3 > 50) {
            Log.w("rbx.achievements.ixp", "PgsExperimentPercent (" + iMo7326k3 + ") exceeds 50, capping to 50");
            iMo7326k3 = 50;
        }
        cachedPercent = iMo7326k3;
        return iMo7326k3;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m31410d() {
        String strMo7096E0 = C1336h.m7066a().mo7096E0();
        Intrinsics.checkNotNullExpressionValue(strMo7096E0, "PgsExperimentCountries(...)");
        List listSplit$default = StringsKt.split$default(strMo7096E0, new String[]{","}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList(C7222q.m30228u(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.m30509n1((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return C7579g.m31417b(CollectionsKt.m30018Q0(arrayList2));
    }
}
