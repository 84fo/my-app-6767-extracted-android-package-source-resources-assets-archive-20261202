package p313nn;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1020p;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.C3924j;
import p140fu.C5446b;
import p140fu.C5447c;
import p634zt.C13933d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.t */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, m29992d2 = {"Lnn/s;", "Landroid/widget/EditText;", "view", BuildConfig.FLAVOR, "b", "(Lnn/s;Landroid/widget/EditText;)V", "Landroid/widget/TextView;", "Lkotlin/Function1;", BuildConfig.FLAVOR, "handler", BuildConfig.FLAVOR, "c", "(Landroid/widget/TextView;Lkotlin/jvm/functions/Function1;Leu/b;)Ljava/lang/Object;", "wf1-core-android"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8811t {

    /* JADX INFO: renamed from: nn.t$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.ui.TextControllerControlEditTextKt$control$subscription$1", m26366f = "TextControllerControlEditText.kt", m26367l = {47}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f33578t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f33579u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC8810s f33580v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ EditText f33581w;

        /* JADX INFO: renamed from: nn.t$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR, "textValue", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
        @InterfaceC6009f(m26365c = "com.squareup.workflow1.ui.TextControllerControlEditTextKt$control$subscription$1$1", m26366f = "TextControllerControlEditText.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class C14179a extends AbstractC6016m implements Function2<String, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f33582t;

            /* JADX INFO: renamed from: u */
            public /* synthetic */ Object f33583u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ EditText f33584v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14179a(EditText editText, InterfaceC4681b<? super C14179a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f33584v = editText;
            }

            @Override // gu.AbstractC6004a
            @NotNull
            public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
                C14179a c14179a = new C14179a(this.f33584v, interfaceC4681b);
                c14179a.f33583u = obj;
                return c14179a;
            }

            @Override // gu.AbstractC6004a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                C5447c.m24843e();
                if (this.f33582t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                String str = (String) this.f33583u;
                if (!Intrinsics.m30301c(str, this.f33584v.getText().toString())) {
                    this.f33584v.setText(str);
                }
                return Unit.f28062a;
            }

            @Override // p638kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull String str, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14179a) create(str, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }
        }

        /* JADX INFO: renamed from: nn.t$a$b */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "updatedText", BuildConfig.FLAVOR, "a", "(Ljava/lang/CharSequence;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class b extends AbstractC7267m implements Function1<CharSequence, Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC8810s f33585i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC8810s interfaceC8810s) {
                super(1);
                this.f33585i = interfaceC8810s;
            }

            /* JADX INFO: renamed from: a */
            public final void m36200a(@Nullable CharSequence charSequence) {
                InterfaceC8810s interfaceC8810s = this.f33585i;
                String string = charSequence == null ? null : charSequence.toString();
                if (string == null) {
                    string = BuildConfig.FLAVOR;
                }
                interfaceC8810s.mo36195c(string);
            }

            @Override // p638kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence) {
                m36200a(charSequence);
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC8810s interfaceC8810s, EditText editText, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f33580v = interfaceC8810s;
            this.f33581w = editText;
        }

        @Override // gu.AbstractC6004a
        @NotNull
        public final InterfaceC4681b<Unit> create(@Nullable Object obj, @NotNull InterfaceC4681b<?> interfaceC4681b) {
            a aVar = new a(this.f33580v, this.f33581w, interfaceC4681b);
            aVar.f33579u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC1021p0 interfaceC1021p0, @Nullable InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f33578t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C3924j.m20025z(C3924j.m19983E(this.f33580v.mo36193a(), new C14179a(this.f33581w, null)), (InterfaceC1021p0) this.f33579u);
                EditText editText = this.f33581w;
                b bVar = new b(this.f33580v);
                this.f33578t = 1;
                if (C8811t.m36198c(editText, bVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }
    }

    /* JADX INFO: renamed from: nn.t$b */
    @Metadata(m29993k = 3, m29994mv = {1, 6, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.squareup.workflow1.ui.TextControllerControlEditTextKt", m26366f = "TextControllerControlEditText.kt", m26367l = {91}, m26368m = "listenForTextChangesUntilCancelled")
    public static final class b extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f33586t;

        /* JADX INFO: renamed from: u */
        public Object f33587u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f33588v;

        /* JADX INFO: renamed from: w */
        public int f33589w;

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f33588v = obj;
            this.f33589w |= Integer.MIN_VALUE;
            return C8811t.m36198c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: nn.t$c */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "a", "(Ljava/lang/Throwable;)V"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class c extends AbstractC7267m implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f33590i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ d f33591j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TextView textView, d dVar) {
            super(1);
            this.f33590i = textView;
            this.f33591j = dVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m36201a(@Nullable Throwable th2) {
            this.f33590i.removeTextChangedListener(this.f33591j);
        }

        @Override // p638kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
            m36201a(th2);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: nn.t$d */
    @Metadata(m29991d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010"}, m29992d2 = {"nn/t$d", "Landroid/text/TextWatcher;", BuildConfig.FLAVOR, "s", BuildConfig.FLAVOR, "start", "before", "count", BuildConfig.FLAVOR, "onTextChanged", "(Ljava/lang/CharSequence;III)V", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "after", "beforeTextChanged", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1<CharSequence, Unit> f33592a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super CharSequence, Unit> function1) {
            this.f33592a = function1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s8) {
            Intrinsics.checkNotNullParameter(s8, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence s8, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence s8, int start, int before, int count) {
            this.f33592a.invoke(s8);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m36197b(@NotNull InterfaceC8810s interfaceC8810s, @NotNull EditText view) {
        InterfaceC0965d2 subscription;
        Intrinsics.checkNotNullParameter(interfaceC8810s, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(C8807p.f33569a);
        C8814w c8814w = tag instanceof C8814w ? (C8814w) tag : null;
        if ((c8814w == null ? null : c8814w.getController()) == interfaceC8810s && c8814w.getSubscription().mo5574b()) {
            return;
        }
        if (c8814w != null && (subscription = c8814w.getSubscription()) != null) {
            InterfaceC0965d2.a.m5621a(subscription, null, 1, null);
        }
        view.setText(interfaceC8810s.mo36194b());
        view.setTag(C8807p.f33569a, new C8814w(interfaceC8810s, C8786c0.m36127c(view, null, new a(interfaceC8810s, view, null), 1, null)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m36198c(TextView textView, Function1<? super CharSequence, Unit> function1, InterfaceC4681b<?> interfaceC4681b) {
        b bVar;
        if (interfaceC4681b instanceof b) {
            bVar = (b) interfaceC4681b;
            int i10 = bVar.f33589w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f33589w = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC4681b);
            }
        } else {
            bVar = new b(interfaceC4681b);
        }
        Object obj = bVar.f33588v;
        Object objM24843e = C5447c.m24843e();
        int i11 = bVar.f33589w;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            bVar.f33586t = textView;
            bVar.f33587u = function1;
            bVar.f33589w = 1;
            C1020p c1020p = new C1020p(C5446b.m24841c(bVar), 1);
            c1020p.m5884G();
            d dVar = new d(function1);
            textView.addTextChangedListener(dVar);
            c1020p.mo5842j(new c(textView, dVar));
            Object objM5908y = c1020p.m5908y();
            if (objM5908y == C5447c.m24843e()) {
                C6011h.m26375c(bVar);
            }
            if (objM5908y == objM24843e) {
                return objM24843e;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
        }
        throw new C13933d();
    }
}
