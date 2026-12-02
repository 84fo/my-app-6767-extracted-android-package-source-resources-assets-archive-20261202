package p584y6;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.AbstractC4734k;
import p265l6.Extras;
import p614z6.EnumC13733c;
import p614z6.EnumC13736f;
import p614z6.Size;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y6.p, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\u0018\u00002\u00020\u0001Bo\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016Jw\u0010\u0017\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b,\u0010!R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b4\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b0\u00108R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b.\u00106\u001a\u0004\b9\u00108R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b*\u0010:\u001a\u0004\b2\u0010;¨\u0006<"}, m29992d2 = {"Ly6/p;", BuildConfig.FLAVOR, "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "Lz6/g;", "size", "Lz6/f;", "scale", "Lz6/c;", "precision", BuildConfig.FLAVOR, "diskCacheKey", "Lew/k;", "fileSystem", "Ly6/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Ll6/l;", "extras", "<init>", "(Landroid/content/Context;Lz6/g;Lz6/f;Lz6/c;Ljava/lang/String;Lew/k;Ly6/c;Ly6/c;Ly6/c;Ll6/l;)V", "a", "(Landroid/content/Context;Lz6/g;Lz6/f;Lz6/c;Ljava/lang/String;Lew/k;Ly6/c;Ly6/c;Ly6/c;Ll6/l;)Ly6/p;", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "b", "Lz6/g;", "k", "()Lz6/g;", "Lz6/f;", "j", "()Lz6/f;", "d", "Lz6/c;", "i", "()Lz6/c;", "e", "Ljava/lang/String;", "f", "Lew/k;", "g", "()Lew/k;", "Ly6/c;", "getMemoryCachePolicy", "()Ly6/c;", "h", "Ll6/l;", "()Ll6/l;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class Options {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Size size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13736f scale;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13733c precision;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String diskCacheKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC4734k fileSystem;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13144c memoryCachePolicy;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13144c diskCachePolicy;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC13144c networkCachePolicy;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Extras extras;

    public Options(@NotNull Context context, @NotNull Size size, @NotNull EnumC13736f enumC13736f, @NotNull EnumC13733c enumC13733c, @Nullable String str, @NotNull AbstractC4734k abstractC4734k, @NotNull EnumC13144c enumC13144c, @NotNull EnumC13144c enumC13144c2, @NotNull EnumC13144c enumC13144c3, @NotNull Extras c7461l) {
        this.context = context;
        this.size = size;
        this.scale = enumC13736f;
        this.precision = enumC13733c;
        this.diskCacheKey = str;
        this.fileSystem = abstractC4734k;
        this.memoryCachePolicy = enumC13144c;
        this.diskCachePolicy = enumC13144c2;
        this.networkCachePolicy = enumC13144c3;
        this.extras = c7461l;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Options m50349b(Options options, Context context, Size size, EnumC13736f enumC13736f, EnumC13733c enumC13733c, String str, AbstractC4734k abstractC4734k, EnumC13144c enumC13144c, EnumC13144c enumC13144c2, EnumC13144c enumC13144c3, Extras c7461l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = options.context;
        }
        if ((i10 & 2) != 0) {
            size = options.size;
        }
        if ((i10 & 4) != 0) {
            enumC13736f = options.scale;
        }
        if ((i10 & 8) != 0) {
            enumC13733c = options.precision;
        }
        if ((i10 & 16) != 0) {
            str = options.diskCacheKey;
        }
        if ((i10 & 32) != 0) {
            abstractC4734k = options.fileSystem;
        }
        if ((i10 & 64) != 0) {
            enumC13144c = options.memoryCachePolicy;
        }
        if ((i10 & Barcode.FORMAT_ITF) != 0) {
            enumC13144c2 = options.diskCachePolicy;
        }
        if ((i10 & Barcode.FORMAT_QR_CODE) != 0) {
            enumC13144c3 = options.networkCachePolicy;
        }
        if ((i10 & Barcode.FORMAT_UPC_A) != 0) {
            c7461l = options.extras;
        }
        EnumC13144c enumC13144c4 = enumC13144c3;
        Extras c7461l2 = c7461l;
        EnumC13144c enumC13144c5 = enumC13144c;
        EnumC13144c enumC13144c6 = enumC13144c2;
        String str2 = str;
        AbstractC4734k abstractC4734k2 = abstractC4734k;
        return options.m50350a(context, size, enumC13736f, enumC13733c, str2, abstractC4734k2, enumC13144c5, enumC13144c6, enumC13144c4, c7461l2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Options m50350a(@NotNull Context context, @NotNull Size size, @NotNull EnumC13736f scale, @NotNull EnumC13733c precision, @Nullable String diskCacheKey, @NotNull AbstractC4734k fileSystem, @NotNull EnumC13144c memoryCachePolicy, @NotNull EnumC13144c diskCachePolicy, @NotNull EnumC13144c networkCachePolicy, @NotNull Extras extras) {
        return new Options(context, size, scale, precision, diskCacheKey, fileSystem, memoryCachePolicy, diskCachePolicy, networkCachePolicy, extras);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final EnumC13144c getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Options)) {
            return false;
        }
        Options options = (Options) other;
        return Intrinsics.m30301c(this.context, options.context) && Intrinsics.m30301c(this.size, options.size) && this.scale == options.scale && this.precision == options.precision && Intrinsics.m30301c(this.diskCacheKey, options.diskCacheKey) && Intrinsics.m30301c(this.fileSystem, options.fileSystem) && this.memoryCachePolicy == options.memoryCachePolicy && this.diskCachePolicy == options.diskCachePolicy && this.networkCachePolicy == options.networkCachePolicy && Intrinsics.m30301c(this.extras, options.extras);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Extras getExtras() {
        return this.extras;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final AbstractC4734k getFileSystem() {
        return this.fileSystem;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final EnumC13144c getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    public int hashCode() {
        int iHashCode = ((((((this.context.hashCode() * 31) + this.size.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31;
        String str = this.diskCacheKey;
        return ((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.fileSystem.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31) + this.extras.hashCode();
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final EnumC13733c getPrecision() {
        return this.precision;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final EnumC13736f getScale() {
        return this.scale;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final Size getSize() {
        return this.size;
    }

    @NotNull
    public String toString() {
        return "Options(context=" + this.context + ", size=" + this.size + ", scale=" + this.scale + ", precision=" + this.precision + ", diskCacheKey=" + this.diskCacheKey + ", fileSystem=" + this.fileSystem + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", extras=" + this.extras + ')';
    }
}
