package p121f4;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p235k2.AbstractC6966u;
import p358p5.C9921g;
import p519w1.C12396a;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f4.u0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u0004\u0018\u00010\u0005*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\f\u001a\u00020\u000b*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJC\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u0014\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001b\u001a\u00020\u000b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010!\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0016\u0010\"\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 ¨\u0006#"}, m29992d2 = {"Lf4/u0;", BuildConfig.FLAVOR, "<init>", "()V", "Lw1/a;", BuildConfig.FLAVOR, "value", "b", "(Lw1/a;Ljava/lang/String;)Ljava/lang/String;", "Landroid/view/View;", "namedViews", BuildConfig.FLAVOR, "d", "(Lw1/a;Lw1/a;)V", "Lf4/q;", "inFragment", "outFragment", BuildConfig.FLAVOR, "isPop", "sharedElements", "isStart", "a", "(Lf4/q;Lf4/q;ZLw1/a;Z)V", BuildConfig.FLAVOR, "views", BuildConfig.FLAVOR, "visibility", "e", "(Ljava/util/List;I)V", "Lf4/w0;", "c", "()Lf4/w0;", "Lf4/w0;", "PLATFORM_IMPL", "SUPPORT_IMPL", "fragment_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C4928u0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C4928u0 f20054a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static final AbstractC4932w0 PLATFORM_IMPL;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static final AbstractC4932w0 SUPPORT_IMPL;

    static {
        C4928u0 c4928u0 = new C4928u0();
        f20054a = c4928u0;
        PLATFORM_IMPL = new C4930v0();
        SUPPORT_IMPL = c4928u0.m23615c();
    }

    /* JADX INFO: renamed from: a */
    public static final void m23611a(@NotNull ComponentCallbacksC4919q inFragment, @NotNull ComponentCallbacksC4919q outFragment, boolean isPop, @NotNull C12396a<String, View> sharedElements, boolean isStart) {
        Intrinsics.checkNotNullParameter(inFragment, "inFragment");
        Intrinsics.checkNotNullParameter(outFragment, "outFragment");
        Intrinsics.checkNotNullParameter(sharedElements, "sharedElements");
        AbstractC6966u abstractC6966uM23543z = isPop ? outFragment.m23543z() : inFragment.m23543z();
        if (abstractC6966uM23543z != null) {
            ArrayList arrayList = new ArrayList(sharedElements.size());
            Iterator<Map.Entry<String, View>> it = sharedElements.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getValue());
            }
            ArrayList arrayList2 = new ArrayList(sharedElements.size());
            Iterator<Map.Entry<String, View>> it2 = sharedElements.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().getKey());
            }
            if (isStart) {
                abstractC6966uM23543z.m29381c(arrayList2, arrayList, null);
            } else {
                abstractC6966uM23543z.m29380b(arrayList2, arrayList, null);
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final String m23612b(@NotNull C12396a<String, String> c12396a, @NotNull String value) {
        Intrinsics.checkNotNullParameter(c12396a, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : c12396a.entrySet()) {
            if (Intrinsics.m30301c(entry.getValue(), value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((String) ((Map.Entry) it.next()).getKey());
        }
        return (String) CollectionsKt.firstOrNull(arrayList);
    }

    /* JADX INFO: renamed from: d */
    public static final void m23613d(@NotNull C12396a<String, String> c12396a, @NotNull C12396a<String, View> namedViews) {
        Intrinsics.checkNotNullParameter(c12396a, "<this>");
        Intrinsics.checkNotNullParameter(namedViews, "namedViews");
        int size = c12396a.getSize();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!namedViews.containsKey(c12396a.m47908j(size))) {
                c12396a.m47906h(size);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m23614e(@NotNull List<? extends View> views, int visibility) {
        Intrinsics.checkNotNullParameter(views, "views");
        Iterator<T> it = views.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(visibility);
        }
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC4932w0 m23615c() {
        try {
            Intrinsics.m30302d(C9921g.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (AbstractC4932w0) C9921g.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
