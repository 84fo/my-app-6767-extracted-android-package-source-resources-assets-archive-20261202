package sr;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p313nn.C8813v;
import p313nn.InterfaceC8810s;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: sr.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\f\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001f\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0011\u0010\"\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0013\u0010%\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010$¨\u0006&"}, m29992d2 = {"Lsr/g;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "initialValue", "monthPlaceholder", BuildConfig.FLAVOR, "monthList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "year", "month", "day", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/List;", "getMonthList", "()Ljava/util/List;", "Lnn/s;", "b", "Lnn/s;", "g", "()Lnn/s;", "yearController", "c", "d", "monthController", "dayController", "Ldv/h;", "e", "Ldv/h;", "()Ldv/h;", "onChanged", "f", "()Ljava/lang/String;", "value", "Ljava/util/Date;", "()Ljava/util/Date;", "dateValue", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11099g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<String> monthList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8810s yearController;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8810s monthController;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8810s dayController;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3920h<String> onChanged;

    /* JADX INFO: renamed from: sr.g$a */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.components.utils.DateController$1", m26366f = "DateController.kt", m26367l = {60}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC3922i<? super String>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f41150t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f41151u;

        /* JADX INFO: renamed from: sr.g$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14221a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i<String> f41153a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C11099g f41154b;

            /* JADX WARN: Multi-variable type inference failed */
            public C14221a(InterfaceC3922i<? super String> interfaceC3922i, C11099g c11099g) {
                this.f41153a = interfaceC3922i;
                this.f41154b = c11099g;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, InterfaceC4681b<? super Unit> interfaceC4681b) {
                Object objEmit = this.f41153a.emit(this.f41154b.m43708f(), interfaceC4681b);
                return objEmit == C5447c.m24843e() ? objEmit : Unit.f28062a;
            }
        }

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = C11099g.this.new a(interfaceC4681b);
            aVar.f41151u = obj;
            return aVar;
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3922i interfaceC3922i = (InterfaceC3922i) this.f41151u;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f41150t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM19981C = C3924j.m19981C(C11099g.this.getYearController().mo36193a(), C11099g.this.getMonthController().mo36193a(), C11099g.this.getDayController().mo36193a());
                C14221a c14221a = new C14221a(interfaceC3922i, C11099g.this);
                this.f41151u = C6015l.m26378a(interfaceC3922i);
                this.f41150t = 1;
                if (interfaceC3920hM19981C.collect(c14221a, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super String> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C11099g(@Nullable String str, @Nullable String str2, @NotNull List<String> monthList) {
        String str3;
        Intrinsics.checkNotNullParameter(monthList, "monthList");
        this.monthList = monthList;
        List listN0 = str != null ? StringsKt.m30463N0(str, new char[]{'-'}, false, 0, 6, null) : null;
        listN0 = (listN0 == null || listN0.size() != 3) ? C7220p.m30218n(BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR) : listN0;
        this.yearController = C8813v.m36202a((String) listN0.get(0));
        try {
            str3 = monthList.get(Integer.parseInt((String) listN0.get(1)) - 1);
        } catch (NumberFormatException unused) {
            str3 = str2 == null ? BuildConfig.FLAVOR : str2;
        }
        this.monthController = C8813v.m36202a(str3);
        this.dayController = C8813v.m36202a((String) listN0.get(2));
        this.onChanged = C3924j.m20022w(new a(null));
    }

    /* JADX INFO: renamed from: a */
    public final String m43703a(String year, String month, String day) {
        int iH0 = CollectionsKt.m30037h0(this.monthList, month);
        String strY0 = iH0 > -1 ? StringsKt.m30523y0(String.valueOf(iH0 + 1), 2, '0') : null;
        if (year == null || year.length() == 0 || strY0 == null || strY0.length() == 0 || day == null || day.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        return year + "-" + strY0 + "-" + day;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Date m43704b() {
        try {
            List listN0 = StringsKt.m30463N0(m43708f(), new char[]{'-'}, false, 0, 6, null);
            Calendar calendar = Calendar.getInstance();
            calendar.set(1, Integer.parseInt((String) listN0.get(0)));
            calendar.set(2, Integer.parseInt((String) listN0.get(1)) - 1);
            calendar.set(5, Integer.parseInt((String) listN0.get(2)));
            return calendar.getTime();
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final InterfaceC8810s getDayController() {
        return this.dayController;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final InterfaceC8810s getMonthController() {
        return this.monthController;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final InterfaceC3920h<String> m43707e() {
        return this.onChanged;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final String m43708f() {
        return m43703a(this.yearController.mo36194b(), this.monthController.mo36194b(), this.dayController.mo36194b());
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final InterfaceC8810s getYearController() {
        return this.yearController;
    }
}
