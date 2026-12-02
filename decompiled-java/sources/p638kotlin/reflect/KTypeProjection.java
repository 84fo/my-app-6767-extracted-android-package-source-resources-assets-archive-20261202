package p638kotlin.reflect;

import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p575xu.EnumC12980n;
import p575xu.InterfaceC12979m;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0012B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0019"}, m29992d2 = {"Lkotlin/reflect/KTypeProjection;", BuildConfig.FLAVOR, "Lxu/n;", "variance", "Lxu/m;", Payload.TYPE, "<init>", "(Lxu/n;Lxu/m;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lxu/n;", "b", "()Lxu/n;", "Lxu/m;", "()Lxu/m;", "c", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class KTypeProjection {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final KTypeProjection f28191d = new KTypeProjection(null, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final EnumC12980n variance;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC12979m type;

    /* JADX INFO: renamed from: kotlin.reflect.KTypeProjection$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lkotlin/reflect/KTypeProjection$a;", BuildConfig.FLAVOR, "<init>", "()V", "Lxu/m;", Payload.TYPE, "Lkotlin/reflect/KTypeProjection;", "a", "(Lxu/m;)Lkotlin/reflect/KTypeProjection;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final KTypeProjection m30425a(@NotNull InterfaceC12979m type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return new KTypeProjection(EnumC12980n.INVARIANT, type);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: kotlin.reflect.KTypeProjection$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C7287b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28194a;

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
            f28194a = iArr;
        }
    }

    public KTypeProjection(@Nullable EnumC12980n enumC12980n, @Nullable InterfaceC12979m interfaceC12979m) {
        String str;
        this.variance = enumC12980n;
        this.type = interfaceC12979m;
        if ((enumC12980n == null) == (interfaceC12979m == null)) {
            return;
        }
        if (enumC12980n == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + enumC12980n + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final InterfaceC12979m getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC12980n getVariance() {
        return this.variance;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KTypeProjection)) {
            return false;
        }
        KTypeProjection kTypeProjection = (KTypeProjection) other;
        return this.variance == kTypeProjection.variance && Intrinsics.m30301c(this.type, kTypeProjection.type);
    }

    public int hashCode() {
        EnumC12980n enumC12980n = this.variance;
        int iHashCode = (enumC12980n == null ? 0 : enumC12980n.hashCode()) * 31;
        InterfaceC12979m interfaceC12979m = this.type;
        return iHashCode + (interfaceC12979m != null ? interfaceC12979m.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        EnumC12980n enumC12980n = this.variance;
        int i10 = enumC12980n == null ? -1 : C7287b.f28194a[enumC12980n.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        if (i10 == 1) {
            return String.valueOf(this.type);
        }
        if (i10 == 2) {
            return "in " + this.type;
        }
        if (i10 != 3) {
            throw new C13944l();
        }
        return "out " + this.type;
    }
}
