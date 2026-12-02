package p638kotlin.jvm.internal;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p349ou.C9807a;
import p575xu.EnumC12980n;
import p575xu.InterfaceC12969c;
import p575xu.InterfaceC12971e;
import p575xu.InterfaceC12979m;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.reflect.KTypeProjection;

/* JADX INFO: renamed from: kotlin.jvm.internal.j0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001dB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0015*\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00018\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R \u0010\t\u001a\u00020\b8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b-\u0010)\u001a\u0004\b,\u0010\u0014R\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001c\u00103\u001a\u00020\u0015*\u0006\u0012\u0002\b\u0003008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, m29992d2 = {"Lkotlin/jvm/internal/j0;", "Lxu/m;", "Lxu/e;", "classifier", BuildConfig.FLAVOR, "Lkotlin/reflect/KTypeProjection;", "arguments", "platformTypeUpperBound", BuildConfig.FLAVOR, "flags", "<init>", "(Lxu/e;Ljava/util/List;Lxu/m;I)V", BuildConfig.FLAVOR, "isMarkedNullable", "(Lxu/e;Ljava/util/List;Z)V", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "convertPrimitiveToWrapper", "g", "(Z)Ljava/lang/String;", "e", "(Lkotlin/reflect/KTypeProjection;)Ljava/lang/String;", "a", "Lxu/e;", "()Lxu/e;", "b", "Ljava/util/List;", "j", "()Ljava/util/List;", "c", "Lxu/m;", "getPlatformTypeUpperBound$kotlin_stdlib", "()Lxu/m;", "getPlatformTypeUpperBound$kotlin_stdlib$annotations", "()V", "d", "I", "getFlags$kotlin_stdlib", "getFlags$kotlin_stdlib$annotations", "l", "()Z", "Ljava/lang/Class;", "k", "(Ljava/lang/Class;)Ljava/lang/String;", "arrayClassName", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7264j0 implements InterfaceC12979m {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC12971e classifier;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<KTypeProjection> arguments;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC12979m platformTypeUpperBound;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int flags;

    /* JADX INFO: renamed from: kotlin.jvm.internal.j0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28172a;

        static {
            int[] iArr = new int[EnumC12980n.values().length];
            try {
                iArr[EnumC12980n.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12980n.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12980n.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f28172a = iArr;
        }
    }

    public C7264j0(@NotNull InterfaceC12971e classifier, @NotNull List<KTypeProjection> arguments, @Nullable InterfaceC12979m interfaceC12979m, int i10) {
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        this.classifier = classifier;
        this.arguments = arguments;
        this.platformTypeUpperBound = interfaceC12979m;
        this.flags = i10;
    }

    /* JADX INFO: renamed from: i */
    public static final CharSequence m30377i(C7264j0 c7264j0, KTypeProjection it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c7264j0.m30379e(it);
    }

    @Override // p575xu.InterfaceC12979m
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public InterfaceC12971e getClassifier() {
        return this.classifier;
    }

    /* JADX INFO: renamed from: e */
    public final String m30379e(KTypeProjection kTypeProjection) {
        String strValueOf;
        if (kTypeProjection.getVariance() == null) {
            return "*";
        }
        InterfaceC12979m interfaceC12979m = kTypeProjection.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String();
        C7264j0 c7264j0 = interfaceC12979m instanceof C7264j0 ? (C7264j0) interfaceC12979m : null;
        if (c7264j0 == null || (strValueOf = c7264j0.m30380g(true)) == null) {
            strValueOf = String.valueOf(kTypeProjection.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String());
        }
        int i10 = b.f28172a[kTypeProjection.getVariance().ordinal()];
        if (i10 == 1) {
            return strValueOf;
        }
        if (i10 == 2) {
            return "in " + strValueOf;
        }
        if (i10 != 3) {
            throw new C13944l();
        }
        return "out " + strValueOf;
    }

    public boolean equals(@Nullable Object other) {
        if (!(other instanceof C7264j0)) {
            return false;
        }
        C7264j0 c7264j0 = (C7264j0) other;
        return Intrinsics.m30301c(getClassifier(), c7264j0.getClassifier()) && Intrinsics.m30301c(m30381j(), c7264j0.m30381j()) && Intrinsics.m30301c(this.platformTypeUpperBound, c7264j0.platformTypeUpperBound) && this.flags == c7264j0.flags;
    }

    /* JADX INFO: renamed from: g */
    public final String m30380g(boolean convertPrimitiveToWrapper) {
        String name;
        InterfaceC12971e classifier = getClassifier();
        InterfaceC12969c interfaceC12969c = classifier instanceof InterfaceC12969c ? (InterfaceC12969c) classifier : null;
        Class<?> clsM39206a = interfaceC12969c != null ? C9807a.m39206a(interfaceC12969c) : null;
        if (clsM39206a == null) {
            name = getClassifier().toString();
        } else if ((this.flags & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsM39206a.isArray()) {
            name = m30382k(clsM39206a);
        } else if (convertPrimitiveToWrapper && clsM39206a.isPrimitive()) {
            InterfaceC12971e classifier2 = getClassifier();
            Intrinsics.m30302d(classifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = C9807a.m39207b((InterfaceC12969c) classifier2).getName();
        } else {
            name = clsM39206a.getName();
        }
        boolean zIsEmpty = m30381j().isEmpty();
        String str = BuildConfig.FLAVOR;
        String strM0 = zIsEmpty ? BuildConfig.FLAVOR : CollectionsKt.m30042m0(m30381j(), ", ", "<", ">", 0, null, new Function1() { // from class: kotlin.jvm.internal.i0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7264j0.m30377i(this.f28166a, (KTypeProjection) obj);
            }
        }, 24, null);
        if (m30383l()) {
            str = "?";
        }
        String str2 = name + strM0 + str;
        InterfaceC12979m interfaceC12979m = this.platformTypeUpperBound;
        if (!(interfaceC12979m instanceof C7264j0)) {
            return str2;
        }
        String strM30380g = ((C7264j0) interfaceC12979m).m30380g(true);
        if (Intrinsics.m30301c(strM30380g, str2)) {
            return str2;
        }
        if (Intrinsics.m30301c(strM30380g, str2 + '?')) {
            return str2 + '!';
        }
        return '(' + str2 + ".." + strM30380g + ')';
    }

    public int hashCode() {
        return (((getClassifier().hashCode() * 31) + m30381j().hashCode()) * 31) + Integer.hashCode(this.flags);
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public List<KTypeProjection> m30381j() {
        return this.arguments;
    }

    /* JADX INFO: renamed from: k */
    public final String m30382k(Class<?> cls) {
        if (Intrinsics.m30301c(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (Intrinsics.m30301c(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (Intrinsics.m30301c(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (Intrinsics.m30301c(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (Intrinsics.m30301c(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (Intrinsics.m30301c(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (Intrinsics.m30301c(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return Intrinsics.m30301c(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    /* JADX INFO: renamed from: l */
    public boolean m30383l() {
        return (this.flags & 1) != 0;
    }

    @NotNull
    public String toString() {
        return m30380g(false) + " (Kotlin reflection is not available)";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7264j0(@NotNull InterfaceC12971e classifier, @NotNull List<KTypeProjection> arguments, boolean z10) {
        this(classifier, arguments, null, z10 ? 1 : 0);
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
    }
}
