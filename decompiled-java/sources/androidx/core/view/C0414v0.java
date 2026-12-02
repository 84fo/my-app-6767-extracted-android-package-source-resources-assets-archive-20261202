package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6014k;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import p140fu.C5447c;
import p605yu.AbstractC13414h;
import p605yu.C13415i;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.sequences.Sequence;

/* JADX INFO: renamed from: androidx.core.view.v0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m29992d2 = {"Landroid/view/View;", "Lkotlin/sequences/Sequence;", "a", "(Landroid/view/View;)Lkotlin/sequences/Sequence;", "allViews", "core-ktx_release"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C0414v0 {

    /* JADX INFO: renamed from: androidx.core.view.v0$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lyu/h;", "Landroid/view/View;", BuildConfig.FLAVOR, "<anonymous>", "(Lyu/h;)V"}, m29993k = 3, m29994mv = {2, 0, 0})
    @InterfaceC6009f(m26365c = "androidx.core.view.ViewKt$allViews$1", m26366f = "View.kt", m26367l = {410, 412}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6014k implements Function2<AbstractC13414h<? super View>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: u */
        public int f2181u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f2182v;

        /* JADX INFO: renamed from: w */
        final /* synthetic */ View f2183w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f2183w = view;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f2183w, interfaceC4681b);
            aVar.f2182v = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r1.m51105f(r5, r4) == r0) goto L17;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AbstractC13414h abstractC13414h;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f2181u;
            if (i10 != 0) {
                if (i10 == 1) {
                    abstractC13414h = (AbstractC13414h) this.f2182v;
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            abstractC13414h = (AbstractC13414h) this.f2182v;
            View view = this.f2183w;
            this.f2182v = abstractC13414h;
            this.f2181u = 1;
            if (abstractC13414h.mo51100a(view, this) != objM24843e) {
            }
            return objM24843e;
            View view2 = this.f2183w;
            if (view2 instanceof ViewGroup) {
                Sequence<View> sequenceM2442b = C0412u0.m2442b((ViewGroup) view2);
                this.f2182v = null;
                this.f2181u = 2;
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC13414h<? super View> abstractC13414h, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(abstractC13414h, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Sequence<View> m2446a(@NotNull View view) {
        return C13415i.m51107b(new a(view, null));
    }
}
