package p550x3;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC1021p0;
import p463tu.InterfaceC11563a;
import p468u3.InterfaceC11606g;
import p468u3.InterfaceC11610i;
import p496v3.C11974b;
import p581y3.AbstractC13047f;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: x3.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ae\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022 \b\u0002\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\b0\u00070\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {BuildConfig.FLAVOR, "name", "Lv3/b;", "Ly3/f;", "corruptionHandler", "Lkotlin/Function1;", "Landroid/content/Context;", BuildConfig.FLAVOR, "Lu3/g;", "produceMigrations", "Lav/p0;", "scope", "Ltu/a;", "Lu3/i;", "a", "(Ljava/lang/String;Lv3/b;Lkotlin/jvm/functions/Function1;Lav/p0;)Ltu/a;", "datastore-preferences_release"}, m29993k = 2, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C12781a {

    /* JADX INFO: renamed from: x3.a$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m29992d2 = {"Landroid/content/Context;", "it", BuildConfig.FLAVOR, "Lu3/g;", "Ly3/f;", "a", "(Landroid/content/Context;)Ljava/util/List;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class a extends AbstractC7267m implements Function1<Context, List<? extends InterfaceC11606g<AbstractC13047f>>> {

        /* JADX INFO: renamed from: i */
        public static final a f46434i = new a();

        public a() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<InterfaceC11606g<AbstractC13047f>> invoke(@NotNull Context it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C7220p.m30215k();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InterfaceC11563a<Context, InterfaceC11610i<AbstractC13047f>> m48596a(@NotNull String name, @Nullable C11974b<AbstractC13047f> c11974b, @NotNull Function1<? super Context, ? extends List<? extends InterfaceC11606g<AbstractC13047f>>> produceMigrations, @NotNull InterfaceC1021p0 scope) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(produceMigrations, "produceMigrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new C12783c(name, c11974b, produceMigrations, scope);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC11563a m48597b(String str, C11974b c11974b, Function1 function1, InterfaceC1021p0 interfaceC1021p0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c11974b = null;
        }
        if ((i10 & 4) != 0) {
            function1 = a.f46434i;
        }
        if ((i10 & 8) != 0) {
            interfaceC1021p0 = C1025q0.m5911a(C0979g1.m5662b().plus(C1063z2.m5969b(null, 1, null)));
        }
        return m48596a(str, c11974b, function1, interfaceC1021p0);
    }
}
