package p139ft;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p255kt.C7378a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.EnumC7307m;
import p638kotlin.text.Regex;
import p638kotlin.text.StringsKt;
import rs.InterfaceC10822b;

/* JADX INFO: renamed from: ft.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u0004\u0018\u00010\u000b*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nH\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\u00020\u00162\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0016*\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m29992d2 = {"Lft/g;", "Lrs/b;", "Lft/o;", "<init>", "()V", BuildConfig.FLAVOR, "expression", "data", "l", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", BuildConfig.FLAVOR, "Lft/h;", "f", "(Ljava/util/List;)Lft/h;", "options", BuildConfig.FLAVOR, "Lkotlin/text/m;", "b", "(Ljava/util/List;)Ljava/util/Set;", BuildConfig.FLAVOR, "regexPattern", Text.type, BuildConfig.FLAVOR, "d", "(Ljava/lang/String;Ljava/lang/String;)Z", "e", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Z", "c", "(Lft/h;)Z", "operations-stdlib_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5431g implements InterfaceC10822b, InterfaceC5439o {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C5431g f21325a = new C5431g();

    /* JADX INFO: renamed from: b */
    public final Set<EnumC7307m> m24814b(List<? extends Object> options) {
        List<? extends Object> list = options;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        for (Object obj : list) {
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.String");
            arrayList.add(EnumC7307m.valueOf((String) obj));
        }
        return CollectionsKt.m30018Q0(arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24815c(MatchArguments matchArguments) {
        List<Object> listM24819a = matchArguments.m24819a();
        return (listM24819a == null || listM24819a.isEmpty()) ? m24816d(matchArguments.getRegexPattern(), matchArguments.getText()) : m24817e(matchArguments.m24819a(), matchArguments.getRegexPattern(), matchArguments.getText());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m24816d(String regexPattern, String text) {
        return new Regex(regexPattern).m30443f(text);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m24817e(List<? extends Object> options, String regexPattern, String text) {
        Set<EnumC7307m> setM24814b = m24814b(options);
        Regex regex = new Regex(regexPattern, setM24814b);
        Set<EnumC7307m> set = setM24814b;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                if (((EnumC7307m) it.next()) == EnumC7307m.MULTILINE) {
                    List listSplit$default = StringsKt.split$default(text, new String[]{"\n"}, false, 0, 6, null);
                    if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
                        return true;
                    }
                    Iterator it2 = listSplit$default.iterator();
                    while (it2.hasNext()) {
                        if (!regex.m30443f((String) it2.next())) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        }
        return regex.m30443f(text);
    }

    /* JADX INFO: renamed from: f */
    public final MatchArguments m24818f(List<? extends Object> list) {
        Object objM52691b;
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Object obj = list.get(0);
            Intrinsics.m30302d(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            Intrinsics.m30302d(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(2);
            Intrinsics.m30302d(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            objM52691b = C13946n.m52691b(new MatchArguments((String) obj, (String) obj2, (List) obj3));
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        if (C13946n.m52694e(objM52691b) == null) {
            return (MatchArguments) objM52691b;
        }
        return null;
    }

    @Override // rs.InterfaceC10822b
    @Nullable
    /* JADX INFO: renamed from: l */
    public Object mo7639l(@Nullable Object expression, @Nullable Object data) {
        MatchArguments matchArgumentsM24818f = m24818f(C7378a.m30855c(expression));
        if (matchArgumentsM24818f != null) {
            return Boolean.valueOf(m24815c(matchArgumentsM24818f));
        }
        return null;
    }
}
