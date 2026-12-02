package p359p6;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p124f7.C4959i;
import p124f7.C4960i0;
import p265l6.C7471v;
import p265l6.InterfaceC7468s;
import p303n6.EnumC8613f;
import p584y6.C13151j;
import p584y6.Options;
import p614z6.EnumC13733c;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: p6.h */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lp6/h;", "Lp6/j;", "Landroid/graphics/drawable/Drawable;", "data", "Ly6/p;", "options", "<init>", "(Landroid/graphics/drawable/Drawable;Ly6/p;)V", "Lp6/i;", "a", "(Leu/b;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "b", "Ly6/p;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9958h implements InterfaceC9960j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Drawable data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Options options;

    /* JADX INFO: renamed from: p6.h$a */
    @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lp6/h$a;", "Lp6/j$a;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "data", "Ly6/p;", "options", "Ll6/s;", "imageLoader", "Lp6/j;", "b", "(Landroid/graphics/drawable/Drawable;Ly6/p;Ll6/s;)Lp6/j;", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC9960j.a<Drawable> {
        @Override // p359p6.InterfaceC9960j.a
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC9960j mo39766a(@NotNull Drawable data, @NotNull Options options, @NotNull InterfaceC7468s imageLoader) {
            return new C9958h(data, options);
        }
    }

    public C9958h(@NotNull Drawable drawable, @NotNull Options options) {
        this.data = drawable;
        this.options = options;
    }

    @Override // p359p6.InterfaceC9960j
    @Nullable
    /* JADX INFO: renamed from: a */
    public Object mo39765a(@NotNull InterfaceC4681b<? super InterfaceC9959i> interfaceC4681b) {
        Drawable bitmapDrawable;
        boolean zM23766j = C4960i0.m23766j(this.data);
        if (zM23766j) {
            bitmapDrawable = new BitmapDrawable(this.options.getContext().getResources(), C4959i.f20131a.m23754a(this.data, C13151j.m50335j(this.options), this.options.getSize(), this.options.getScale(), this.options.getPrecision() == EnumC13733c.INEXACT));
        } else {
            bitmapDrawable = this.data;
        }
        return new ImageFetchResult(C7471v.m31145c(bitmapDrawable), zM23766j, EnumC8613f.MEMORY);
    }
}
