package li;

import ai.C0192h;
import android.util.Log;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: li.f */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0006R\u001b\u0010\n\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, m29992d2 = {"Lli/f;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "b", "()Z", "c", "Lzt/h;", "d", "isPgsModuleInstalled", "NativeShell_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7578f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C7578f f28897a = new C7578f();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h isPgsModuleInstalled = C13941i.m52686a(new Function0() { // from class: li.e
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(C7578f.m31412e());
        }
    });

    /* JADX INFO: renamed from: e */
    public static final boolean m31412e() {
        boolean zM625k = C0192h.m625k("pgs");
        Log.i("rbx.achievements.pgsrollout", "isPgsModuleInstalled: " + zM625k);
        return zM625k;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31413b() {
        return C1336h.m7066a().mo7294g() ? m31415d() : m31414c();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31414c() {
        String strMo7357p = C1336h.m7066a().mo7357p();
        Intrinsics.checkNotNullExpressionValue(strMo7357p, "PgsRolloutCountries(...)");
        List listSplit$default = StringsKt.split$default(strMo7357p, new String[]{","}, false, 0, 6, null);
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

    /* JADX INFO: renamed from: d */
    public final boolean m31415d() {
        return ((Boolean) isPgsModuleInstalled.getValue()).booleanValue();
    }
}
