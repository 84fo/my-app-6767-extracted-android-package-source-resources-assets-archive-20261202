package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p400qu.InterfaceC10549a;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: androidx.core.view.u0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m29992d2 = {"Landroid/view/ViewGroup;", BuildConfig.FLAVOR, "Landroid/view/View;", "c", "(Landroid/view/ViewGroup;)Ljava/util/Iterator;", "Lkotlin/sequences/Sequence;", "a", "(Landroid/view/ViewGroup;)Lkotlin/sequences/Sequence;", "children", "b", "descendants", "core-ktx_release"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0412u0 {

    /* JADX INFO: renamed from: androidx.core.view.u0$a */
    @Metadata(m29991d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m29992d2 = {"androidx/core/view/u0$a", "Lkotlin/sequences/Sequence;", "Landroid/view/View;", BuildConfig.FLAVOR, "iterator", "()Ljava/util/Iterator;", "core-ktx_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class a implements Sequence<View> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f2176a;

        public a(ViewGroup viewGroup) {
            this.f2176a = viewGroup;
        }

        @Override // p638kotlin.sequences.Sequence
        public Iterator<View> iterator() {
            return C0412u0.m2443c(this.f2176a);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.u0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class b implements Function1<View, Iterator<? extends View>> {

        /* JADX INFO: renamed from: a */
        public static final b f2177a = new b();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<View> invoke(View view) {
            Sequence<View> sequenceM2441a;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (sequenceM2441a = C0412u0.m2441a(viewGroup)) == null) {
                return null;
            }
            return sequenceM2441a.iterator();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.u0$c */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m29992d2 = {"androidx/core/view/u0$c", BuildConfig.FLAVOR, "Landroid/view/View;", BuildConfig.FLAVOR, "hasNext", "()Z", "b", "()Landroid/view/View;", BuildConfig.FLAVOR, "remove", "()V", BuildConfig.FLAVOR, "a", "I", "index", "core-ktx_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class c implements Iterator<View>, InterfaceC10549a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int index;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f2179b;

        public c(ViewGroup viewGroup) {
            this.f2179b = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f2179b;
            int i10 = this.index;
            this.index = i10 + 1;
            View childAt = viewGroup.getChildAt(i10);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.f2179b.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f2179b;
            int i10 = this.index - 1;
            this.index = i10;
            viewGroup.removeViewAt(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.u0$d */
    @Metadata(m29991d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"androidx/core/view/u0$d", "Lkotlin/sequences/Sequence;", BuildConfig.FLAVOR, "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class d implements Sequence<View> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewGroup f2180a;

        public d(ViewGroup viewGroup) {
            this.f2180a = viewGroup;
        }

        @Override // p638kotlin.sequences.Sequence
        public Iterator<View> iterator() {
            return new C0390k0(C0412u0.m2441a(this.f2180a).iterator(), b.f2177a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Sequence<View> m2441a(@NotNull ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Sequence<View> m2442b(@NotNull ViewGroup viewGroup) {
        return new d(viewGroup);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final Iterator<View> m2443c(@NotNull ViewGroup viewGroup) {
        return new c(viewGroup);
    }
}
