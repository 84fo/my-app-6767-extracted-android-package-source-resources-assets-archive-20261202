package p359p6;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4751v;
import p124f7.C4951e;
import p124f7.C4959i;
import p124f7.C4960i0;
import p124f7.C4975x;
import p265l6.C7455h0;
import p265l6.C7457i0;
import p265l6.C7471v;
import p265l6.InterfaceC7468s;
import p303n6.C8627t;
import p303n6.C8628u;
import p303n6.EnumC8613f;
import p584y6.C13151j;
import p584y6.Options;
import p614z6.EnumC13733c;
import p634zt.C13933d;
import p638kotlin.Metadata;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: p6.n */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lp6/n;", "Lp6/j;", "Ll6/h0;", "data", "Ly6/p;", "options", "<init>", "(Ll6/h0;Ly6/p;)V", "Lp6/i;", "a", "(Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "b", "(Ll6/h0;)Ljava/lang/Void;", "Ll6/h0;", "Ly6/p;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9964n implements InterfaceC9960j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C7455h0 data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: p6.n$a */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Lp6/n$a;", "Lp6/j$a;", "Ll6/h0;", "<init>", "()V", "data", BuildConfig.FLAVOR, "c", "(Ll6/h0;)Z", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Lp6/j;", "b", "(Ll6/h0;Ly6/p;Ll6/s;)Lp6/j;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC9960j.a<C7455h0> {
        /* JADX INFO: renamed from: c */
        private final boolean m39786c(C7455h0 data) {
            return Intrinsics.m30301c(data.getScheme(), "android.resource");
        }

        @Override // p359p6.InterfaceC9960j.a
        @Nullable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC9960j mo39766a(@NotNull C7455h0 data, @NotNull Options options, @NotNull InterfaceC7468s imageLoader) {
            if (m39786c(data)) {
                return new C9964n(data, options);
            }
            return null;
        }
    }

    public C9964n(@NotNull C7455h0 c7455h0, @NotNull Options options) {
        this.data = c7455h0;
        this.options = options;
    }

    @Override // p359p6.InterfaceC9960j
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo39765a(@NotNull InterfaceC4681b<? super InterfaceC9959i> interfaceC4681b) {
        Integer intOrNull;
        String authority = this.data.getAuthority();
        if (authority != null) {
            if (StringsKt.m30512p0(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) CollectionsKt.m30045p0(C7457i0.m31084f(this.data));
                if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) {
                    m39785b(this.data);
                    throw new C13933d();
                }
                int iIntValue = intOrNull.intValue();
                Context context = this.options.getContext();
                Resources resources = Intrinsics.m30301c(authority, context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                String strM23803b = C4975x.f20162a.m23803b(typedValue.string.toString());
                if (!Intrinsics.m30301c(strM23803b, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new SourceFetchResult(C8627t.m35546a(C4751v.m22556c(C4751v.m22563j(resources.openRawResource(iIntValue, typedValue2))), this.options.getFileSystem(), new C8628u(authority, iIntValue, typedValue2.density)), strM23803b, EnumC8613f.DISK);
                }
                Drawable drawableM23729c = Intrinsics.m30301c(authority, context.getPackageName()) ? C4951e.m23729c(context, iIntValue) : C4951e.m23732f(context, resources, iIntValue);
                boolean zM23766j = C4960i0.m23766j(drawableM23729c);
                if (zM23766j) {
                    drawableM23729c = new BitmapDrawable(context.getResources(), C4959i.f20131a.m23754a(drawableM23729c, C13151j.m50335j(this.options), this.options.getSize(), this.options.getScale(), this.options.getPrecision() == EnumC13733c.INEXACT));
                }
                return new ImageFetchResult(C7471v.m31145c(drawableM23729c), zM23766j, EnumC8613f.DISK);
            }
        }
        m39785b(this.data);
        throw new C13933d();
    }

    /* JADX INFO: renamed from: b */
    public final Void m39785b(C7455h0 data) {
        throw new IllegalStateException("Invalid android.resource URI: " + data);
    }
}
