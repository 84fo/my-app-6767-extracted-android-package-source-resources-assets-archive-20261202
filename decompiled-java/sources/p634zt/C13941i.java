package p634zt;

import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zt.i */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"T", "Lkotlin/Function0;", "initializer", "Lzt/h;", "a", "(Lkotlin/jvm/functions/Function0;)Lzt/h;", "Lzt/k;", "mode", "b", "(Lzt/k;Lkotlin/jvm/functions/Function0;)Lzt/h;", "kotlin-stdlib"}, m29993k = 5, m29994mv = {2, 2, 0}, m29996xi = 49, m29997xs = "kotlin/LazyKt")
public class C13941i {

    /* JADX INFO: renamed from: zt.i$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50563a;

        static {
            int[] iArr = new int[EnumC13943k.values().length];
            try {
                iArr[EnumC13943k.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC13943k.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC13943k.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f50563a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static <T> InterfaceC13940h<T> m52686a(@NotNull Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        DefaultConstructorMarker defaultConstructorMarker = null;
        return new C13949q(initializer, defaultConstructorMarker, 2, defaultConstructorMarker);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC13940h<T> m52687b(@NotNull EnumC13943k mode, @NotNull Function0<? extends T> initializer) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        int i10 = a.f50563a[mode.ordinal()];
        int i11 = 2;
        if (i10 == 1) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            return new C13949q(initializer, defaultConstructorMarker, i11, defaultConstructorMarker);
        }
        if (i10 == 2) {
            return new C13948p(initializer);
        }
        if (i10 == 3) {
            return new C13936e0(initializer);
        }
        throw new C13944l();
    }
}
