package p121f4;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.InterfaceC0399o;
import androidx.core.view.InterfaceC0405r;
import androidx.fragment.app.FragmentContainerView;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p089e.AbstractC3979m0;
import p089e.BackEventCompat;
import p089e.C3985p0;
import p089e.InterfaceC3989r0;
import p094e4.C4062b;
import p095e5.C4069f;
import p095e5.InterfaceC4072i;
import p143g.AbstractC5477d;
import p143g.AbstractC5480g;
import p143g.C5474a;
import p143g.C5482i;
import p143g.InterfaceC5475b;
import p143g.InterfaceC5481h;
import p148g4.C5628c;
import p158h.AbstractC6062a;
import p158h.C6068g;
import p158h.C6070i;
import p235k2.C6953h;
import p235k2.C6964s;
import p235k2.InterfaceC6960o;
import p235k2.InterfaceC6961p;
import p261l2.InterfaceC7421e;
import p261l2.InterfaceC7422f;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: f4.k0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4908k0 {

    /* JADX INFO: renamed from: U */
    public static boolean f19785U = false;

    /* JADX INFO: renamed from: V */
    public static boolean f19786V = true;

    /* JADX INFO: renamed from: A */
    public ComponentCallbacksC4919q f19787A;

    /* JADX INFO: renamed from: F */
    public AbstractC5477d<Intent> f19792F;

    /* JADX INFO: renamed from: G */
    public AbstractC5477d<C5482i> f19793G;

    /* JADX INFO: renamed from: H */
    public AbstractC5477d<String[]> f19794H;

    /* JADX INFO: renamed from: J */
    public boolean f19796J;

    /* JADX INFO: renamed from: K */
    public boolean f19797K;

    /* JADX INFO: renamed from: L */
    public boolean f19798L;

    /* JADX INFO: renamed from: M */
    public boolean f19799M;

    /* JADX INFO: renamed from: N */
    public boolean f19800N;

    /* JADX INFO: renamed from: O */
    public ArrayList<C4882a> f19801O;

    /* JADX INFO: renamed from: P */
    public ArrayList<Boolean> f19802P;

    /* JADX INFO: renamed from: Q */
    public ArrayList<ComponentCallbacksC4919q> f19803Q;

    /* JADX INFO: renamed from: R */
    public C4914n0 f19804R;

    /* JADX INFO: renamed from: S */
    public C5628c.c f19805S;

    /* JADX INFO: renamed from: b */
    public boolean f19808b;

    /* JADX INFO: renamed from: e */
    public ArrayList<ComponentCallbacksC4919q> f19811e;

    /* JADX INFO: renamed from: g */
    public C3985p0 f19813g;

    /* JADX INFO: renamed from: x */
    public AbstractC4883a0<?> f19830x;

    /* JADX INFO: renamed from: y */
    public AbstractC4933x f19831y;

    /* JADX INFO: renamed from: z */
    public ComponentCallbacksC4919q f19832z;

    /* JADX INFO: renamed from: a */
    public final ArrayList<p> f19807a = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final C4924s0 f19809c = new C4924s0();

    /* JADX INFO: renamed from: d */
    public ArrayList<C4882a> f19810d = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public final LayoutInflaterFactory2C4889c0 f19812f = new LayoutInflaterFactory2C4889c0(this);

    /* JADX INFO: renamed from: h */
    public C4882a f19814h = null;

    /* JADX INFO: renamed from: i */
    public boolean f19815i = false;

    /* JADX INFO: renamed from: j */
    public final AbstractC3979m0 f19816j = new b(false);

    /* JADX INFO: renamed from: k */
    public final AtomicInteger f19817k = new AtomicInteger();

    /* JADX INFO: renamed from: l */
    public final Map<String, C4888c> f19818l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m */
    public final Map<String, Bundle> f19819m = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: n */
    public final Map<String, n> f19820n = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: o */
    public ArrayList<o> f19821o = new ArrayList<>();

    /* JADX INFO: renamed from: p */
    public final C4892d0 f19822p = new C4892d0(this);

    /* JADX INFO: renamed from: q */
    public final CopyOnWriteArrayList<InterfaceC4916o0> f19823q = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: r */
    public final InterfaceC12772a<Configuration> f19824r = new InterfaceC12772a() { // from class: f4.e0
        @Override // p549x2.InterfaceC12772a
        public final void accept(Object obj) {
            AbstractC4908k0.m23251f(this.f19720a, (Configuration) obj);
        }
    };

    /* JADX INFO: renamed from: s */
    public final InterfaceC12772a<Integer> f19825s = new InterfaceC12772a() { // from class: f4.f0
        @Override // p549x2.InterfaceC12772a
        public final void accept(Object obj) {
            AbstractC4908k0.m23246a(this.f19769a, (Integer) obj);
        }
    };

    /* JADX INFO: renamed from: t */
    public final InterfaceC12772a<C6953h> f19826t = new InterfaceC12772a() { // from class: f4.g0
        @Override // p549x2.InterfaceC12772a
        public final void accept(Object obj) {
            AbstractC4908k0.m23250e(this.f19771a, (C6953h) obj);
        }
    };

    /* JADX INFO: renamed from: u */
    public final InterfaceC12772a<C6964s> f19827u = new InterfaceC12772a() { // from class: f4.h0
        @Override // p549x2.InterfaceC12772a
        public final void accept(Object obj) {
            AbstractC4908k0.m23249d(this.f19774a, (C6964s) obj);
        }
    };

    /* JADX INFO: renamed from: v */
    public final InterfaceC0405r f19828v = new c();

    /* JADX INFO: renamed from: w */
    public int f19829w = -1;

    /* JADX INFO: renamed from: B */
    public C4937z f19788B = null;

    /* JADX INFO: renamed from: C */
    public C4937z f19789C = new d();

    /* JADX INFO: renamed from: D */
    public InterfaceC4893d1 f19790D = null;

    /* JADX INFO: renamed from: E */
    public InterfaceC4893d1 f19791E = new e();

    /* JADX INFO: renamed from: I */
    public ArrayDeque<m> f19795I = new ArrayDeque<>();

    /* JADX INFO: renamed from: T */
    public Runnable f19806T = new f();

    /* JADX INFO: renamed from: f4.k0$a */
    public class a implements InterfaceC5475b<Map<String, Boolean>> {
        public a() {
        }

        @Override // p143g.InterfaceC5475b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo5368a(Map<String, Boolean> map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            m mVarPollFirst = AbstractC4908k0.this.f19795I.pollFirst();
            if (mVarPollFirst == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = mVarPollFirst.f19847a;
            int i11 = mVarPollFirst.f19848b;
            ComponentCallbacksC4919q componentCallbacksC4919qM23581i = AbstractC4908k0.this.f19809c.m23581i(str);
            if (componentCallbacksC4919qM23581i != null) {
                componentCallbacksC4919qM23581i.m23488Z0(i11, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: f4.k0$b */
    public class b extends AbstractC3979m0 {
        public b(boolean z10) {
            super(z10);
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackCancelled() {
            if (AbstractC4908k0.m23245N0(3)) {
                Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = " + AbstractC4908k0.f19786V + " fragment manager " + AbstractC4908k0.this);
            }
            if (AbstractC4908k0.f19786V) {
                AbstractC4908k0.this.m23351s();
            }
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackPressed() {
            if (AbstractC4908k0.m23245N0(3)) {
                Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = " + AbstractC4908k0.f19786V + " fragment manager " + AbstractC4908k0.this);
            }
            AbstractC4908k0.this.m23279J0();
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackProgressed(@NonNull BackEventCompat backEventCompat) {
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "handleOnBackProgressed. PREDICTIVE_BACK = " + AbstractC4908k0.f19786V + " fragment manager " + AbstractC4908k0.this);
            }
            AbstractC4908k0 abstractC4908k0 = AbstractC4908k0.this;
            if (abstractC4908k0.f19814h != null) {
                int i10 = 0;
                Iterator<AbstractC4890c1> it = abstractC4908k0.m23372z(new ArrayList<>(Collections.singletonList(AbstractC4908k0.this.f19814h)), 0, 1).iterator();
                while (it.hasNext()) {
                    it.next().m23116A(backEventCompat);
                }
                ArrayList<o> arrayList = AbstractC4908k0.this.f19821o;
                int size = arrayList.size();
                while (i10 < size) {
                    o oVar = arrayList.get(i10);
                    i10++;
                    oVar.m23388b(backEventCompat);
                }
            }
        }

        @Override // p089e.AbstractC3979m0
        public void handleOnBackStarted(@NonNull BackEventCompat backEventCompat) {
            if (AbstractC4908k0.m23245N0(3)) {
                Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = " + AbstractC4908k0.f19786V + " fragment manager " + AbstractC4908k0.this);
            }
            if (AbstractC4908k0.f19786V) {
                AbstractC4908k0.this.m23315c0();
                AbstractC4908k0.this.m23327i1();
            }
        }
    }

    /* JADX INFO: renamed from: f4.k0$c */
    public class c implements InterfaceC0405r {
        public c() {
        }

        @Override // androidx.core.view.InterfaceC0405r
        /* JADX INFO: renamed from: a */
        public void mo2399a(@NonNull Menu menu) {
            AbstractC4908k0.this.m23289P(menu);
        }

        @Override // androidx.core.view.InterfaceC0405r
        /* JADX INFO: renamed from: b */
        public void mo2400b(@NonNull Menu menu) {
            AbstractC4908k0.this.m23297T(menu);
        }

        @Override // androidx.core.view.InterfaceC0405r
        /* JADX INFO: renamed from: c */
        public boolean mo2401c(@NonNull MenuItem menuItem) {
            return AbstractC4908k0.this.m23287O(menuItem);
        }

        @Override // androidx.core.view.InterfaceC0405r
        /* JADX INFO: renamed from: d */
        public void mo2402d(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            AbstractC4908k0.this.m23275H(menu, menuInflater);
        }
    }

    /* JADX INFO: renamed from: f4.k0$d */
    public class d extends C4937z {
        public d() {
        }

        @Override // p121f4.C4937z
        @NonNull
        /* JADX INFO: renamed from: a */
        public ComponentCallbacksC4919q mo23376a(@NonNull ClassLoader classLoader, @NonNull String str) {
            return AbstractC4908k0.this.m23261A0().m23665c(AbstractC4908k0.this.m23261A0().getContext(), str, null);
        }
    }

    /* JADX INFO: renamed from: f4.k0$e */
    public class e implements InterfaceC4893d1 {
        public e() {
        }

        @Override // p121f4.InterfaceC4893d1
        @NonNull
        /* JADX INFO: renamed from: a */
        public AbstractC4890c1 mo23189a(@NonNull ViewGroup viewGroup) {
            return new C4897f(viewGroup);
        }
    }

    /* JADX INFO: renamed from: f4.k0$f */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC4908k0.this.m23321f0(true);
        }
    }

    /* JADX INFO: renamed from: f4.k0$g */
    public class g implements InterfaceC0710p {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f19839a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4918p0 f19840b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC0702l f19841c;

        public g(String str, InterfaceC4918p0 interfaceC4918p0, AbstractC0702l abstractC0702l) {
            this.f19839a = str;
            this.f19840b = interfaceC4918p0;
            this.f19841c = abstractC0702l;
        }

        @Override // androidx.p637lifecycle.InterfaceC0710p
        /* JADX INFO: renamed from: g */
        public void mo3605g(@NonNull InterfaceC0716s interfaceC0716s, @NonNull AbstractC0702l.a aVar) {
            Bundle bundle;
            if (aVar == AbstractC0702l.a.ON_START && (bundle = (Bundle) AbstractC4908k0.this.f19819m.get(this.f19839a)) != null) {
                this.f19840b.mo23384a(this.f19839a, bundle);
                AbstractC4908k0.this.m23366x(this.f19839a);
            }
            if (aVar == AbstractC0702l.a.ON_DESTROY) {
                this.f19841c.mo3681d(this);
                AbstractC4908k0.this.f19820n.remove(this.f19839a);
            }
        }
    }

    /* JADX INFO: renamed from: f4.k0$h */
    public class h implements InterfaceC4916o0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f19843a;

        public h(ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f19843a = componentCallbacksC4919q;
        }

        @Override // p121f4.InterfaceC4916o0
        /* JADX INFO: renamed from: b */
        public void mo23377b(@NonNull AbstractC4908k0 abstractC4908k0, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f19843a.m23436D0(componentCallbacksC4919q);
        }
    }

    /* JADX INFO: renamed from: f4.k0$i */
    public class i implements InterfaceC5475b<C5474a> {
        public i() {
        }

        @Override // p143g.InterfaceC5475b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo5368a(C5474a c5474a) {
            m mVarPollLast = AbstractC4908k0.this.f19795I.pollLast();
            if (mVarPollLast == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = mVarPollLast.f19847a;
            int i10 = mVarPollLast.f19848b;
            ComponentCallbacksC4919q componentCallbacksC4919qM23581i = AbstractC4908k0.this.f19809c.m23581i(str);
            if (componentCallbacksC4919qM23581i != null) {
                componentCallbacksC4919qM23581i.mo7007A0(i10, c5474a.getResultCode(), c5474a.getData());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: f4.k0$j */
    public class j implements InterfaceC5475b<C5474a> {
        public j() {
        }

        @Override // p143g.InterfaceC5475b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo5368a(C5474a c5474a) {
            m mVarPollFirst = AbstractC4908k0.this.f19795I.pollFirst();
            if (mVarPollFirst == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = mVarPollFirst.f19847a;
            int i10 = mVarPollFirst.f19848b;
            ComponentCallbacksC4919q componentCallbacksC4919qM23581i = AbstractC4908k0.this.f19809c.m23581i(str);
            if (componentCallbacksC4919qM23581i != null) {
                componentCallbacksC4919qM23581i.mo7007A0(i10, c5474a.getResultCode(), c5474a.getData());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* JADX INFO: renamed from: f4.k0$k */
    public static class k extends AbstractC6062a<C5482i, C5474a> {
        @Override // p158h.AbstractC6062a
        @NonNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Intent createIntent(@NonNull Context context, C5482i c5482i) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent fillInIntent = c5482i.getFillInIntent();
            if (fillInIntent != null && (bundleExtra = fillInIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                fillInIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (fillInIntent.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    c5482i = new C5482i.a(c5482i.getIntentSender()).m24984b(null).m24985c(c5482i.getFlagsValues(), c5482i.getFlagsMask()).m24983a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", c5482i);
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // p158h.AbstractC6062a
        @NonNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C5474a parseResult(int i10, Intent intent) {
            return new C5474a(i10, intent);
        }
    }

    /* JADX INFO: renamed from: f4.k0$l */
    public static abstract class l {
    }

    /* JADX INFO: renamed from: f4.k0$n */
    public static class n implements InterfaceC4918p0 {

        /* JADX INFO: renamed from: a */
        public final AbstractC0702l f19849a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC4918p0 f19850b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC0710p f19851c;

        public n(@NonNull AbstractC0702l abstractC0702l, @NonNull InterfaceC4918p0 interfaceC4918p0, @NonNull InterfaceC0710p interfaceC0710p) {
            this.f19849a = abstractC0702l;
            this.f19850b = interfaceC4918p0;
            this.f19851c = interfaceC0710p;
        }

        @Override // p121f4.InterfaceC4918p0
        /* JADX INFO: renamed from: a */
        public void mo23384a(@NonNull String str, @NonNull Bundle bundle) {
            this.f19850b.mo23384a(str, bundle);
        }

        /* JADX INFO: renamed from: b */
        public boolean m23385b(AbstractC0702l.b bVar) {
            return this.f19849a.getState().m3688b(bVar);
        }

        /* JADX INFO: renamed from: c */
        public void m23386c() {
            this.f19849a.mo3681d(this.f19851c);
        }
    }

    /* JADX INFO: renamed from: f4.k0$o */
    public interface o {
        /* JADX INFO: renamed from: a */
        default void m23387a(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, boolean z10) {
        }

        /* JADX INFO: renamed from: b */
        default void m23388b(@NonNull BackEventCompat backEventCompat) {
        }

        /* JADX INFO: renamed from: c */
        default void m23389c() {
        }

        /* JADX INFO: renamed from: d */
        default void m23390d(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, boolean z10) {
        }

        void onBackStackChanged();
    }

    /* JADX INFO: renamed from: f4.k0$p */
    public interface p {
        /* JADX INFO: renamed from: a */
        boolean mo23078a(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    /* JADX INFO: renamed from: f4.k0$q */
    public class q implements p {

        /* JADX INFO: renamed from: a */
        public final String f19852a;

        /* JADX INFO: renamed from: b */
        public final int f19853b;

        /* JADX INFO: renamed from: c */
        public final int f19854c;

        public q(String str, int i10, int i11) {
            this.f19852a = str;
            this.f19853b = i10;
            this.f19854c = i11;
        }

        @Override // p121f4.AbstractC4908k0.p
        /* JADX INFO: renamed from: a */
        public boolean mo23078a(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            ComponentCallbacksC4919q componentCallbacksC4919q = AbstractC4908k0.this.f19787A;
            if (componentCallbacksC4919q == null || this.f19853b >= 0 || this.f19852a != null || !componentCallbacksC4919q.m23530u().m23318d1()) {
                return AbstractC4908k0.this.m23324g1(arrayList, arrayList2, this.f19852a, this.f19853b, this.f19854c);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: f4.k0$r */
    public class r implements p {
        public r() {
        }

        @Override // p121f4.AbstractC4908k0.p
        /* JADX INFO: renamed from: a */
        public boolean mo23078a(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            boolean zM23325h1 = AbstractC4908k0.this.m23325h1(arrayList, arrayList2);
            if (!AbstractC4908k0.this.f19821o.isEmpty() && arrayList.size() > 0) {
                boolean zBooleanValue = arrayList2.get(arrayList.size() - 1).booleanValue();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size = arrayList.size();
                int i10 = 0;
                int i11 = 0;
                while (i11 < size) {
                    C4882a c4882a = arrayList.get(i11);
                    i11++;
                    linkedHashSet.addAll(AbstractC4908k0.this.m23352s0(c4882a));
                }
                ArrayList<o> arrayList3 = AbstractC4908k0.this.f19821o;
                int size2 = arrayList3.size();
                while (i10 < size2) {
                    o oVar = arrayList3.get(i10);
                    i10++;
                    o oVar2 = oVar;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        oVar2.m23387a((ComponentCallbacksC4919q) it.next(), zBooleanValue);
                    }
                }
            }
            return zM23325h1;
        }
    }

    /* JADX INFO: renamed from: H0 */
    public static ComponentCallbacksC4919q m23244H0(@NonNull View view) {
        Object tag = view.getTag(C4062b.f17030a);
        if (tag instanceof ComponentCallbacksC4919q) {
            return (ComponentCallbacksC4919q) tag;
        }
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public static boolean m23245N0(int i10) {
        return f19785U || Log.isLoggable("FragmentManager", i10);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m23246a(AbstractC4908k0 abstractC4908k0, Integer num) {
        if (abstractC4908k0.m23290P0() && num.intValue() == 80) {
            abstractC4908k0.m23280K(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m23248c(AbstractC4908k0 abstractC4908k0) {
        ArrayList<o> arrayList = abstractC4908k0.f19821o;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            o oVar = arrayList.get(i10);
            i10++;
            oVar.m23389c();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m23249d(AbstractC4908k0 abstractC4908k0, C6964s c6964s) {
        if (abstractC4908k0.m23290P0()) {
            abstractC4908k0.m23295S(c6964s.getIsInPictureInPictureMode(), false);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m23250e(AbstractC4908k0 abstractC4908k0, C6953h c6953h) {
        if (abstractC4908k0.m23290P0()) {
            abstractC4908k0.m23282L(c6953h.getIsInMultiWindowMode(), false);
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m23251f(AbstractC4908k0 abstractC4908k0, Configuration configuration) {
        if (abstractC4908k0.m23290P0()) {
            abstractC4908k0.m23269E(configuration, false);
        }
    }

    /* JADX INFO: renamed from: h0 */
    public static void m23254h0(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            C4882a c4882a = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                c4882a.m23086u(-1);
                c4882a.m23073A();
            } else {
                c4882a.m23086u(1);
                c4882a.m23091z();
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: o1 */
    public static int m23257o1(int i10) {
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 == 8194) {
            return 4097;
        }
        if (i10 == 8197) {
            return 4100;
        }
        if (i10 != 4099) {
            return i10 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    @NonNull
    /* JADX INFO: renamed from: p0 */
    public static AbstractC4908k0 m23258p0(@NonNull View view) {
        ActivityC4929v activityC4929v;
        ComponentCallbacksC4919q componentCallbacksC4919qM23259q0 = m23259q0(view);
        if (componentCallbacksC4919qM23259q0 != null) {
            if (componentCallbacksC4919qM23259q0.m23517p0()) {
                return componentCallbacksC4919qM23259q0.m23530u();
            }
            throw new IllegalStateException("The Fragment " + componentCallbacksC4919qM23259q0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activityC4929v = null;
                break;
            }
            if (context instanceof ActivityC4929v) {
                activityC4929v = (ActivityC4929v) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (activityC4929v != null) {
            return activityC4929v.m23624l1();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    /* JADX INFO: renamed from: q0 */
    public static ComponentCallbacksC4919q m23259q0(@NonNull View view) {
        while (view != null) {
            ComponentCallbacksC4919q componentCallbacksC4919qM23244H0 = m23244H0(view);
            if (componentCallbacksC4919qM23244H0 != null) {
                return componentCallbacksC4919qM23244H0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: A */
    public C4922r0 m23260A(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        C4922r0 c4922r0M23586n = this.f19809c.m23586n(componentCallbacksC4919q.f19936f);
        if (c4922r0M23586n != null) {
            return c4922r0M23586n;
        }
        C4922r0 c4922r0 = new C4922r0(this.f19822p, this.f19809c, componentCallbacksC4919q);
        c4922r0.m23564o(this.f19830x.getContext().getClassLoader());
        c4922r0.m23568s(this.f19829w);
        return c4922r0;
    }

    @NonNull
    /* JADX INFO: renamed from: A0 */
    public AbstractC4883a0<?> m23261A0() {
        return this.f19830x;
    }

    /* JADX INFO: renamed from: A1 */
    public final void m23262A1() {
        synchronized (this.f19807a) {
            try {
                if (!this.f19807a.isEmpty()) {
                    this.f19816j.setEnabled(true);
                    if (m23245N0(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z10 = m23358u0() > 0 && m23296S0(this.f19832z);
                if (m23245N0(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z10);
                }
                this.f19816j.setEnabled(z10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public void m23263B(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (m23245N0(2)) {
            Log.v("FragmentManager", "detach: " + componentCallbacksC4919q);
        }
        if (componentCallbacksC4919q.f19904D) {
            return;
        }
        componentCallbacksC4919q.f19904D = true;
        if (componentCallbacksC4919q.f19942l) {
            if (m23245N0(2)) {
                Log.v("FragmentManager", "remove from detach: " + componentCallbacksC4919q);
            }
            this.f19809c.m23593u(componentCallbacksC4919q);
            if (m23288O0(componentCallbacksC4919q)) {
                this.f19796J = true;
            }
            m23365w1(componentCallbacksC4919q);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: B0 */
    public LayoutInflater.Factory2 m23264B0() {
        return this.f19812f;
    }

    /* JADX INFO: renamed from: C */
    public void m23265C() {
        this.f19797K = false;
        this.f19798L = false;
        this.f19804R.m23404p(false);
        m23305X(4);
    }

    @NonNull
    /* JADX INFO: renamed from: C0 */
    public C4892d0 m23266C0() {
        return this.f19822p;
    }

    /* JADX INFO: renamed from: D */
    public void m23267D() {
        this.f19797K = false;
        this.f19798L = false;
        this.f19804R.m23404p(false);
        m23305X(0);
    }

    /* JADX INFO: renamed from: D0 */
    public ComponentCallbacksC4919q m23268D0() {
        return this.f19832z;
    }

    /* JADX INFO: renamed from: E */
    public void m23269E(@NonNull Configuration configuration, boolean z10) {
        if (z10 && (this.f19830x instanceof InterfaceC7421e)) {
            m23374z1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.m23500i1(configuration);
                if (z10) {
                    componentCallbacksC4919q.f19954x.m23269E(configuration, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    public ComponentCallbacksC4919q m23270E0() {
        return this.f19787A;
    }

    /* JADX INFO: renamed from: F */
    public boolean m23271F(@NonNull MenuItem menuItem) {
        if (this.f19829w < 1) {
            return false;
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null && componentCallbacksC4919q.m23503j1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    /* JADX INFO: renamed from: F0 */
    public InterfaceC4893d1 m23272F0() {
        InterfaceC4893d1 interfaceC4893d1 = this.f19790D;
        if (interfaceC4893d1 != null) {
            return interfaceC4893d1;
        }
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f19832z;
        return componentCallbacksC4919q != null ? componentCallbacksC4919q.f19952v.m23272F0() : this.f19791E;
    }

    /* JADX INFO: renamed from: G */
    public void m23273G() {
        this.f19797K = false;
        this.f19798L = false;
        this.f19804R.m23404p(false);
        m23305X(1);
    }

    /* JADX INFO: renamed from: G0 */
    public C5628c.c m23274G0() {
        return this.f19805S;
    }

    /* JADX INFO: renamed from: H */
    public boolean m23275H(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f19829w < 1) {
            return false;
        }
        ArrayList<ComponentCallbacksC4919q> arrayList = null;
        boolean z10 = false;
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null && m23294R0(componentCallbacksC4919q) && componentCallbacksC4919q.m23508l1(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(componentCallbacksC4919q);
                z10 = true;
            }
        }
        if (this.f19811e != null) {
            for (int i10 = 0; i10 < this.f19811e.size(); i10++) {
                ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f19811e.get(i10);
                if (arrayList == null || !arrayList.contains(componentCallbacksC4919q2)) {
                    componentCallbacksC4919q2.m23456L0();
                }
            }
        }
        this.f19811e = arrayList;
        return z10;
    }

    /* JADX INFO: renamed from: I */
    public void m23276I() {
        this.f19799M = true;
        m23321f0(true);
        m23315c0();
        m23363w();
        m23305X(-1);
        Object obj = this.f19830x;
        if (obj instanceof InterfaceC7422f) {
            ((InterfaceC7422f) obj).mo20195j(this.f19825s);
        }
        Object obj2 = this.f19830x;
        if (obj2 instanceof InterfaceC7421e) {
            ((InterfaceC7421e) obj2).mo20196p0(this.f19824r);
        }
        Object obj3 = this.f19830x;
        if (obj3 instanceof InterfaceC6960o) {
            ((InterfaceC6960o) obj3).mo20198y(this.f19826t);
        }
        Object obj4 = this.f19830x;
        if (obj4 instanceof InterfaceC6961p) {
            ((InterfaceC6961p) obj4).mo20194h0(this.f19827u);
        }
        Object obj5 = this.f19830x;
        if ((obj5 instanceof InterfaceC0399o) && this.f19832z == null) {
            ((InterfaceC0399o) obj5).mo1153Q(this.f19828v);
        }
        this.f19830x = null;
        this.f19831y = null;
        this.f19832z = null;
        if (this.f19813g != null) {
            this.f19816j.remove();
            this.f19813g = null;
        }
        AbstractC5477d<Intent> abstractC5477d = this.f19792F;
        if (abstractC5477d != null) {
            abstractC5477d.mo5387d();
            this.f19793G.mo5387d();
            this.f19794H.mo5387d();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: I0 */
    public C0680b1 m23277I0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        return this.f19804R.m23401m(componentCallbacksC4919q);
    }

    /* JADX INFO: renamed from: J */
    public void m23278J() {
        m23305X(1);
    }

    /* JADX INFO: renamed from: J0 */
    public void m23279J0() {
        this.f19815i = true;
        m23321f0(true);
        int i10 = 0;
        this.f19815i = false;
        if (!f19786V || this.f19814h == null) {
            if (this.f19816j.getIsEnabled()) {
                if (m23245N0(3)) {
                    Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                }
                m23318d1();
                return;
            } else {
                if (m23245N0(3)) {
                    Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                }
                this.f19813g.m20220i();
                return;
            }
        }
        if (!this.f19821o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(m23352s0(this.f19814h));
            ArrayList<o> arrayList = this.f19821o;
            int size = arrayList.size();
            int i11 = 0;
            while (i11 < size) {
                o oVar = arrayList.get(i11);
                i11++;
                o oVar2 = oVar;
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    oVar2.m23390d((ComponentCallbacksC4919q) it.next(), true);
                }
            }
        }
        ArrayList<AbstractC4926t0.a> arrayList2 = this.f19814h.f20027c;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            AbstractC4926t0.a aVar = arrayList2.get(i12);
            i12++;
            ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.f19944n = false;
            }
        }
        Iterator<AbstractC4890c1> it2 = m23372z(new ArrayList<>(Collections.singletonList(this.f19814h)), 0, 1).iterator();
        while (it2.hasNext()) {
            it2.next().m23123f();
        }
        ArrayList<AbstractC4926t0.a> arrayList3 = this.f19814h.f20027c;
        int size3 = arrayList3.size();
        while (i10 < size3) {
            AbstractC4926t0.a aVar2 = arrayList3.get(i10);
            i10++;
            ComponentCallbacksC4919q componentCallbacksC4919q2 = aVar2.f20045b;
            if (componentCallbacksC4919q2 != null && componentCallbacksC4919q2.f19910J == null) {
                m23260A(componentCallbacksC4919q2).m23562m();
            }
        }
        this.f19814h = null;
        m23262A1();
        if (m23245N0(3)) {
            Log.d("FragmentManager", "Op is being set to null");
            Log.d("FragmentManager", "OnBackPressedCallback enabled=" + this.f19816j.getIsEnabled() + " for  FragmentManager " + this);
        }
    }

    /* JADX INFO: renamed from: K */
    public void m23280K(boolean z10) {
        if (z10 && (this.f19830x instanceof InterfaceC7422f)) {
            m23374z1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.m23523r1();
                if (z10) {
                    componentCallbacksC4919q.f19954x.m23280K(true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    public void m23281K0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (m23245N0(2)) {
            Log.v("FragmentManager", "hide: " + componentCallbacksC4919q);
        }
        if (componentCallbacksC4919q.f19903C) {
            return;
        }
        componentCallbacksC4919q.f19903C = true;
        componentCallbacksC4919q.f19917Q = true ^ componentCallbacksC4919q.f19917Q;
        m23365w1(componentCallbacksC4919q);
    }

    /* JADX INFO: renamed from: L */
    public void m23282L(boolean z10, boolean z11) {
        if (z11 && (this.f19830x instanceof InterfaceC6960o)) {
            m23374z1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.m23526s1(z10);
                if (z11) {
                    componentCallbacksC4919q.f19954x.m23282L(z10, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m23283L0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (componentCallbacksC4919q.f19942l && m23288O0(componentCallbacksC4919q)) {
            this.f19796J = true;
        }
    }

    /* JADX INFO: renamed from: M */
    public void m23284M(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        Iterator<InterfaceC4916o0> it = this.f19823q.iterator();
        while (it.hasNext()) {
            it.next().mo23377b(this, componentCallbacksC4919q);
        }
    }

    /* JADX INFO: renamed from: M0 */
    public boolean m23285M0() {
        return this.f19799M;
    }

    /* JADX INFO: renamed from: N */
    public void m23286N() {
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23584l()) {
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.mo7018P0(componentCallbacksC4919q.m23522r0());
                componentCallbacksC4919q.f19954x.m23286N();
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public boolean m23287O(@NonNull MenuItem menuItem) {
        if (this.f19829w < 1) {
            return false;
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null && componentCallbacksC4919q.m23529t1(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m23288O0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        return (componentCallbacksC4919q.f19907G && componentCallbacksC4919q.f19908H) || componentCallbacksC4919q.f19954x.m23354t();
    }

    /* JADX INFO: renamed from: P */
    public void m23289P(@NonNull Menu menu) {
        if (this.f19829w < 1) {
            return;
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.m23532u1(menu);
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final boolean m23290P0() {
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f19832z;
        if (componentCallbacksC4919q == null) {
            return true;
        }
        return componentCallbacksC4919q.m23517p0() && this.f19832z.m23455L().m23290P0();
    }

    /* JADX INFO: renamed from: Q */
    public final void m23291Q(ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (componentCallbacksC4919q == null || !componentCallbacksC4919q.equals(m23331k0(componentCallbacksC4919q.f19936f))) {
            return;
        }
        componentCallbacksC4919q.m23542y1();
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m23292Q0(ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (componentCallbacksC4919q == null) {
            return false;
        }
        return componentCallbacksC4919q.m23522r0();
    }

    /* JADX INFO: renamed from: R */
    public void m23293R() {
        m23305X(5);
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m23294R0(ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (componentCallbacksC4919q == null) {
            return true;
        }
        return componentCallbacksC4919q.m23528t0();
    }

    /* JADX INFO: renamed from: S */
    public void m23295S(boolean z10, boolean z11) {
        if (z11 && (this.f19830x instanceof InterfaceC6961p)) {
            m23374z1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.m23536w1(z10);
                if (z11) {
                    componentCallbacksC4919q.f19954x.m23295S(z10, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: S0 */
    public boolean m23296S0(ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (componentCallbacksC4919q == null) {
            return true;
        }
        AbstractC4908k0 abstractC4908k0 = componentCallbacksC4919q.f19952v;
        return componentCallbacksC4919q.equals(abstractC4908k0.m23270E0()) && m23296S0(abstractC4908k0.f19832z);
    }

    /* JADX INFO: renamed from: T */
    public boolean m23297T(@NonNull Menu menu) {
        boolean z10 = false;
        if (this.f19829w < 1) {
            return false;
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null && m23294R0(componentCallbacksC4919q) && componentCallbacksC4919q.m23539x1(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m23298T0(int i10) {
        return this.f19829w >= i10;
    }

    /* JADX INFO: renamed from: U */
    public void m23299U() {
        m23262A1();
        m23291Q(this.f19787A);
    }

    /* JADX INFO: renamed from: U0 */
    public boolean m23300U0() {
        return this.f19797K || this.f19798L;
    }

    /* JADX INFO: renamed from: V */
    public void m23301V() {
        this.f19797K = false;
        this.f19798L = false;
        this.f19804R.m23404p(false);
        m23305X(7);
    }

    /* JADX INFO: renamed from: V0 */
    public void m23302V0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull Intent intent, int i10, Bundle bundle) {
        if (this.f19792F == null) {
            this.f19830x.m23101n(componentCallbacksC4919q, intent, i10, bundle);
            return;
        }
        this.f19795I.addLast(new m(componentCallbacksC4919q.f19936f, i10));
        if (bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f19792F.m24957b(intent);
    }

    /* JADX INFO: renamed from: W */
    public void m23303W() {
        this.f19797K = false;
        this.f19798L = false;
        this.f19804R.m23404p(false);
        m23305X(5);
    }

    /* JADX INFO: renamed from: W0 */
    public void m23304W0(int i10, boolean z10) {
        AbstractC4883a0<?> abstractC4883a0;
        if (this.f19830x == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f19829w) {
            this.f19829w = i10;
            this.f19809c.m23592t();
            m23371y1();
            if (this.f19796J && (abstractC4883a0 = this.f19830x) != null && this.f19829w == 7) {
                abstractC4883a0.mo23102o();
                this.f19796J = false;
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m23305X(int i10) {
        try {
            this.f19808b = true;
            this.f19809c.m23576d(i10);
            m23304W0(i10, false);
            Iterator<AbstractC4890c1> it = m23369y().iterator();
            while (it.hasNext()) {
                it.next().m23132q();
            }
            this.f19808b = false;
            m23321f0(true);
        } catch (Throwable th2) {
            this.f19808b = false;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: X0 */
    public void m23306X0() {
        if (this.f19830x == null) {
            return;
        }
        this.f19797K = false;
        this.f19798L = false;
        this.f19804R.m23404p(false);
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23587o()) {
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.m23541y0();
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m23307Y() {
        this.f19798L = true;
        this.f19804R.m23404p(true);
        m23305X(4);
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m23308Y0(@NonNull FragmentContainerView fragmentContainerView) {
        View view;
        for (C4922r0 c4922r0 : this.f19809c.m23583k()) {
            ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
            if (componentCallbacksC4919qM23560k.f19901A == fragmentContainerView.getId() && (view = componentCallbacksC4919qM23560k.f19911K) != null && view.getParent() == null) {
                componentCallbacksC4919qM23560k.f19910J = fragmentContainerView;
                c4922r0.m23551b();
                c4922r0.m23562m();
            }
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m23309Z() {
        m23305X(2);
    }

    /* JADX INFO: renamed from: Z0 */
    public void m23310Z0(@NonNull C4922r0 c4922r0) {
        ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
        if (componentCallbacksC4919qM23560k.f19912L) {
            if (this.f19808b) {
                this.f19800N = true;
            } else {
                componentCallbacksC4919qM23560k.f19912L = false;
                c4922r0.m23562m();
            }
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m23311a0() {
        if (this.f19800N) {
            this.f19800N = false;
            m23371y1();
        }
    }

    /* JADX INFO: renamed from: a1 */
    public void m23312a1() {
        m23317d0(new q(null, -1, 0), false);
    }

    /* JADX INFO: renamed from: b0 */
    public void m23313b0(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        int size;
        String str2 = str + "    ";
        this.f19809c.m23577e(str, fileDescriptor, printWriter, strArr);
        ArrayList<ComponentCallbacksC4919q> arrayList = this.f19811e;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size; i10++) {
                ComponentCallbacksC4919q componentCallbacksC4919q = this.f19811e.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(componentCallbacksC4919q.toString());
            }
        }
        int size2 = this.f19810d.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size2; i11++) {
                C4882a c4882a = this.f19810d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(c4882a.toString());
                c4882a.m23089x(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f19817k.get());
        synchronized (this.f19807a) {
            try {
                int size3 = this.f19807a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i12 = 0; i12 < size3; i12++) {
                        p pVar = this.f19807a.get(i12);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i12);
                        printWriter.print(": ");
                        printWriter.println(pVar);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f19830x);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f19831y);
        if (this.f19832z != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f19832z);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f19829w);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f19797K);
        printWriter.print(" mStopped=");
        printWriter.print(this.f19798L);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f19799M);
        if (this.f19796J) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f19796J);
        }
    }

    /* JADX INFO: renamed from: b1 */
    public void m23314b1(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            m23317d0(new q(null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m23315c0() {
        Iterator<AbstractC4890c1> it = m23369y().iterator();
        while (it.hasNext()) {
            it.next().m23132q();
        }
    }

    /* JADX INFO: renamed from: c1 */
    public void m23316c1(String str, int i10) {
        m23317d0(new q(str, -1, i10), false);
    }

    /* JADX INFO: renamed from: d0 */
    public void m23317d0(@NonNull p pVar, boolean z10) {
        if (!z10) {
            if (this.f19830x == null) {
                if (!this.f19799M) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            m23357u();
        }
        synchronized (this.f19807a) {
            try {
                if (this.f19830x == null) {
                    if (!z10) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f19807a.add(pVar);
                    m23347q1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: d1 */
    public boolean m23318d1() {
        return m23322f1(null, -1, 0);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m23319e0(boolean z10) {
        if (this.f19808b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f19830x == null) {
            if (!this.f19799M) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f19830x.getHandler().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z10) {
            m23357u();
        }
        if (this.f19801O == null) {
            this.f19801O = new ArrayList<>();
            this.f19802P = new ArrayList<>();
        }
    }

    /* JADX INFO: renamed from: e1 */
    public boolean m23320e1(int i10, int i11) {
        if (i10 >= 0) {
            return m23322f1(null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    /* JADX INFO: renamed from: f0 */
    public boolean m23321f0(boolean z10) {
        C4882a c4882a;
        m23319e0(z10);
        boolean z11 = false;
        if (!this.f19815i && (c4882a = this.f19814h) != null) {
            c4882a.f19646u = false;
            c4882a.m23087v();
            if (m23245N0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f19814h + " as part of execPendingActions for actions " + this.f19807a);
            }
            this.f19814h.m23088w(false, false);
            this.f19807a.add(0, this.f19814h);
            ArrayList<AbstractC4926t0.a> arrayList = this.f19814h.f20027c;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                AbstractC4926t0.a aVar = arrayList.get(i10);
                i10++;
                ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
                if (componentCallbacksC4919q != null) {
                    componentCallbacksC4919q.f19944n = false;
                }
            }
            this.f19814h = null;
        }
        while (m23355t0(this.f19801O, this.f19802P)) {
            z11 = true;
            this.f19808b = true;
            try {
                m23332k1(this.f19801O, this.f19802P);
                m23360v();
            } catch (Throwable th2) {
                m23360v();
                throw th2;
            }
        }
        m23262A1();
        m23311a0();
        this.f19809c.m23574b();
        return z11;
    }

    /* JADX INFO: renamed from: f1 */
    public final boolean m23322f1(String str, int i10, int i11) {
        m23321f0(false);
        m23319e0(true);
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f19787A;
        if (componentCallbacksC4919q != null && i10 < 0 && str == null && componentCallbacksC4919q.m23530u().m23318d1()) {
            return true;
        }
        boolean zM23324g1 = m23324g1(this.f19801O, this.f19802P, str, i10, i11);
        if (zM23324g1) {
            this.f19808b = true;
            try {
                m23332k1(this.f19801O, this.f19802P);
                m23360v();
            } catch (Throwable th2) {
                m23360v();
                throw th2;
            }
        }
        m23262A1();
        m23311a0();
        this.f19809c.m23574b();
        return zM23324g1;
    }

    /* JADX INFO: renamed from: g0 */
    public void m23323g0(@NonNull p pVar, boolean z10) {
        if (z10 && (this.f19830x == null || this.f19799M)) {
            return;
        }
        m23319e0(z10);
        C4882a c4882a = this.f19814h;
        boolean z11 = false;
        if (c4882a != null) {
            c4882a.f19646u = false;
            c4882a.m23087v();
            if (m23245N0(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.f19814h + " as part of execSingleAction for action " + pVar);
            }
            this.f19814h.m23088w(false, false);
            boolean zMo23078a = this.f19814h.mo23078a(this.f19801O, this.f19802P);
            ArrayList<AbstractC4926t0.a> arrayList = this.f19814h.f20027c;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                AbstractC4926t0.a aVar = arrayList.get(i10);
                i10++;
                ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
                if (componentCallbacksC4919q != null) {
                    componentCallbacksC4919q.f19944n = false;
                }
            }
            this.f19814h = null;
            z11 = zMo23078a;
        }
        boolean zMo23078a2 = pVar.mo23078a(this.f19801O, this.f19802P);
        if (z11 || zMo23078a2) {
            this.f19808b = true;
            try {
                m23332k1(this.f19801O, this.f19802P);
                m23360v();
            } catch (Throwable th2) {
                m23360v();
                throw th2;
            }
        }
        m23262A1();
        m23311a0();
        this.f19809c.m23574b();
    }

    /* JADX INFO: renamed from: g1 */
    public boolean m23324g1(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2, String str, int i10, int i11) {
        int iM23334l0 = m23334l0(str, i10, (i11 & 1) != 0);
        if (iM23334l0 < 0) {
            return false;
        }
        for (int size = this.f19810d.size() - 1; size >= iM23334l0; size--) {
            arrayList.add(this.f19810d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    /* JADX INFO: renamed from: h1 */
    public boolean m23325h1(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (m23245N0(2)) {
            Log.v("FragmentManager", "FragmentManager has the following pending actions inside of prepareBackStackState: " + this.f19807a);
        }
        int i10 = 0;
        if (this.f19810d.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            return false;
        }
        ArrayList<C4882a> arrayList3 = this.f19810d;
        C4882a c4882a = arrayList3.get(arrayList3.size() - 1);
        this.f19814h = c4882a;
        ArrayList<AbstractC4926t0.a> arrayList4 = c4882a.f20027c;
        int size = arrayList4.size();
        while (i10 < size) {
            AbstractC4926t0.a aVar = arrayList4.get(i10);
            i10++;
            ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
            if (componentCallbacksC4919q != null) {
                componentCallbacksC4919q.f19944n = true;
            }
        }
        return m23324g1(arrayList, arrayList2, null, -1, 0);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m23326i0(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i10, int i11) {
        boolean z10 = arrayList.get(i10).f20042r;
        ArrayList<ComponentCallbacksC4919q> arrayList3 = this.f19803Q;
        if (arrayList3 == null) {
            this.f19803Q = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.f19803Q.addAll(this.f19809c.m23587o());
        ComponentCallbacksC4919q componentCallbacksC4919qM23270E0 = m23270E0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            C4882a c4882a = arrayList.get(i12);
            componentCallbacksC4919qM23270E0 = !arrayList2.get(i12).booleanValue() ? c4882a.m23074B(this.f19803Q, componentCallbacksC4919qM23270E0) : c4882a.m23077E(this.f19803Q, componentCallbacksC4919qM23270E0);
            z11 = z11 || c4882a.f20033i;
        }
        this.f19803Q.clear();
        if (!z10 && this.f19829w >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                ArrayList<AbstractC4926t0.a> arrayList4 = arrayList.get(i13).f20027c;
                int size = arrayList4.size();
                int i14 = 0;
                while (i14 < size) {
                    AbstractC4926t0.a aVar = arrayList4.get(i14);
                    i14++;
                    ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
                    if (componentCallbacksC4919q != null && componentCallbacksC4919q.f19952v != null) {
                        this.f19809c.m23590r(m23260A(componentCallbacksC4919q));
                    }
                }
            }
        }
        m23254h0(arrayList, arrayList2, i10, i11);
        boolean zBooleanValue = arrayList2.get(i11 - 1).booleanValue();
        if (z11 && !this.f19821o.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i15 = 0;
            while (i15 < size2) {
                C4882a c4882a2 = arrayList.get(i15);
                i15++;
                linkedHashSet.addAll(m23352s0(c4882a2));
            }
            if (this.f19814h == null) {
                ArrayList<o> arrayList5 = this.f19821o;
                int size3 = arrayList5.size();
                int i16 = 0;
                while (i16 < size3) {
                    o oVar = arrayList5.get(i16);
                    i16++;
                    o oVar2 = oVar;
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        oVar2.m23387a((ComponentCallbacksC4919q) it.next(), zBooleanValue);
                    }
                }
                ArrayList<o> arrayList6 = this.f19821o;
                int size4 = arrayList6.size();
                int i17 = 0;
                while (i17 < size4) {
                    o oVar3 = arrayList6.get(i17);
                    i17++;
                    o oVar4 = oVar3;
                    Iterator it2 = linkedHashSet.iterator();
                    while (it2.hasNext()) {
                        oVar4.m23390d((ComponentCallbacksC4919q) it2.next(), zBooleanValue);
                    }
                }
            }
        }
        for (int i18 = i10; i18 < i11; i18++) {
            C4882a c4882a3 = arrayList.get(i18);
            if (zBooleanValue) {
                for (int size5 = c4882a3.f20027c.size() - 1; size5 >= 0; size5--) {
                    ComponentCallbacksC4919q componentCallbacksC4919q2 = c4882a3.f20027c.get(size5).f20045b;
                    if (componentCallbacksC4919q2 != null) {
                        m23260A(componentCallbacksC4919q2).m23562m();
                    }
                }
            } else {
                ArrayList<AbstractC4926t0.a> arrayList7 = c4882a3.f20027c;
                int size6 = arrayList7.size();
                int i19 = 0;
                while (i19 < size6) {
                    AbstractC4926t0.a aVar2 = arrayList7.get(i19);
                    i19++;
                    ComponentCallbacksC4919q componentCallbacksC4919q3 = aVar2.f20045b;
                    if (componentCallbacksC4919q3 != null) {
                        m23260A(componentCallbacksC4919q3).m23562m();
                    }
                }
            }
        }
        m23304W0(this.f19829w, true);
        for (AbstractC4890c1 abstractC4890c1 : m23372z(arrayList, i10, i11)) {
            abstractC4890c1.m23119D(zBooleanValue);
            abstractC4890c1.m23139z();
            abstractC4890c1.m23129n();
        }
        while (i10 < i11) {
            C4882a c4882a4 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && c4882a4.f19647v >= 0) {
                c4882a4.f19647v = -1;
            }
            c4882a4.m23076D();
            i10++;
        }
        if (z11) {
            m23338m1();
        }
    }

    /* JADX INFO: renamed from: i1 */
    public void m23327i1() {
        m23317d0(new r(), false);
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m23328j0() {
        boolean zM23321f0 = m23321f0(true);
        m23349r0();
        return zM23321f0;
    }

    /* JADX INFO: renamed from: j1 */
    public void m23329j1(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (m23245N0(2)) {
            Log.v("FragmentManager", "remove: " + componentCallbacksC4919q + " nesting=" + componentCallbacksC4919q.f19951u);
        }
        boolean zM23525s0 = componentCallbacksC4919q.m23525s0();
        if (componentCallbacksC4919q.f19904D && zM23525s0) {
            return;
        }
        this.f19809c.m23593u(componentCallbacksC4919q);
        if (m23288O0(componentCallbacksC4919q)) {
            this.f19796J = true;
        }
        componentCallbacksC4919q.f19943m = true;
        m23365w1(componentCallbacksC4919q);
    }

    /* JADX INFO: renamed from: k */
    public void m23330k(C4882a c4882a) {
        this.f19810d.add(c4882a);
    }

    /* JADX INFO: renamed from: k0 */
    public ComponentCallbacksC4919q m23331k0(@NonNull String str) {
        return this.f19809c.m23578f(str);
    }

    /* JADX INFO: renamed from: k1 */
    public final void m23332k1(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f20042r) {
                if (i11 != i10) {
                    m23326i0(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f20042r) {
                        i11++;
                    }
                }
                m23326i0(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            m23326i0(arrayList, arrayList2, i11, size);
        }
    }

    /* JADX INFO: renamed from: l */
    public C4922r0 m23333l(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        String str = componentCallbacksC4919q.f19920T;
        if (str != null) {
            C5628c.m25506f(componentCallbacksC4919q, str);
        }
        if (m23245N0(2)) {
            Log.v("FragmentManager", "add: " + componentCallbacksC4919q);
        }
        C4922r0 c4922r0M23260A = m23260A(componentCallbacksC4919q);
        componentCallbacksC4919q.f19952v = this;
        this.f19809c.m23590r(c4922r0M23260A);
        if (!componentCallbacksC4919q.f19904D) {
            this.f19809c.m23573a(componentCallbacksC4919q);
            componentCallbacksC4919q.f19943m = false;
            if (componentCallbacksC4919q.f19911K == null) {
                componentCallbacksC4919q.f19917Q = false;
            }
            if (m23288O0(componentCallbacksC4919q)) {
                this.f19796J = true;
            }
        }
        return c4922r0M23260A;
    }

    /* JADX INFO: renamed from: l0 */
    public final int m23334l0(String str, int i10, boolean z10) {
        if (this.f19810d.isEmpty()) {
            return -1;
        }
        if (str == null && i10 < 0) {
            if (z10) {
                return 0;
            }
            return this.f19810d.size() - 1;
        }
        int size = this.f19810d.size() - 1;
        while (size >= 0) {
            C4882a c4882a = this.f19810d.get(size);
            if ((str != null && str.equals(c4882a.m23075C())) || (i10 >= 0 && i10 == c4882a.f19647v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z10) {
            if (size == this.f19810d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C4882a c4882a2 = this.f19810d.get(size - 1);
            if ((str == null || !str.equals(c4882a2.m23075C())) && (i10 < 0 || i10 != c4882a2.f19647v)) {
                break;
            }
            size--;
        }
        return size;
    }

    /* JADX INFO: renamed from: l1 */
    public void m23335l1(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        this.f19804R.m23403o(componentCallbacksC4919q);
    }

    /* JADX INFO: renamed from: m */
    public void m23336m(@NonNull InterfaceC4916o0 interfaceC4916o0) {
        this.f19823q.add(interfaceC4916o0);
    }

    /* JADX INFO: renamed from: m0 */
    public ComponentCallbacksC4919q m23337m0(int i10) {
        return this.f19809c.m23579g(i10);
    }

    /* JADX INFO: renamed from: m1 */
    public final void m23338m1() {
        for (int i10 = 0; i10 < this.f19821o.size(); i10++) {
            this.f19821o.get(i10).onBackStackChanged();
        }
    }

    /* JADX INFO: renamed from: n */
    public void m23339n(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        this.f19804R.m23394e(componentCallbacksC4919q);
    }

    /* JADX INFO: renamed from: n0 */
    public ComponentCallbacksC4919q m23340n0(String str) {
        return this.f19809c.m23580h(str);
    }

    /* JADX INFO: renamed from: n1 */
    public void m23341n1(Parcelable parcelable) {
        C4922r0 c4922r0;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f19830x.getContext().getClassLoader());
                this.f19819m.put(str.substring(7), bundle2);
            }
        }
        HashMap<String, Bundle> map = new HashMap<>();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f19830x.getContext().getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        this.f19809c.m23596x(map);
        C4912m0 c4912m0 = (C4912m0) bundle3.getParcelable("state");
        if (c4912m0 == null) {
            return;
        }
        this.f19809c.m23594v();
        ArrayList<String> arrayList = c4912m0.f19860a;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            String str3 = arrayList.get(i10);
            i10++;
            Bundle bundleM23572B = this.f19809c.m23572B(str3, null);
            if (bundleM23572B != null) {
                ComponentCallbacksC4919q componentCallbacksC4919qM23398i = this.f19804R.m23398i(((C4920q0) bundleM23572B.getParcelable("state")).f19996b);
                if (componentCallbacksC4919qM23398i != null) {
                    if (m23245N0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + componentCallbacksC4919qM23398i);
                    }
                    c4922r0 = new C4922r0(this.f19822p, this.f19809c, componentCallbacksC4919qM23398i, bundleM23572B);
                } else {
                    c4922r0 = new C4922r0(this.f19822p, this.f19809c, this.f19830x.getContext().getClassLoader(), m23370y0(), bundleM23572B);
                }
                ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
                componentCallbacksC4919qM23560k.f19929b = bundleM23572B;
                componentCallbacksC4919qM23560k.f19952v = this;
                if (m23245N0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + componentCallbacksC4919qM23560k.f19936f + "): " + componentCallbacksC4919qM23560k);
                }
                c4922r0.m23564o(this.f19830x.getContext().getClassLoader());
                this.f19809c.m23590r(c4922r0);
                c4922r0.m23568s(this.f19829w);
            }
        }
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19804R.m23400l()) {
            if (!this.f19809c.m23575c(componentCallbacksC4919q.f19936f)) {
                if (m23245N0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + componentCallbacksC4919q + " that was not found in the set of active Fragments " + c4912m0.f19860a);
                }
                this.f19804R.m23403o(componentCallbacksC4919q);
                componentCallbacksC4919q.f19952v = this;
                C4922r0 c4922r1 = new C4922r0(this.f19822p, this.f19809c, componentCallbacksC4919q);
                c4922r1.m23568s(1);
                c4922r1.m23562m();
                componentCallbacksC4919q.f19943m = true;
                c4922r1.m23562m();
            }
        }
        this.f19809c.m23595w(c4912m0.f19861b);
        if (c4912m0.f19862c != null) {
            this.f19810d = new ArrayList<>(c4912m0.f19862c.length);
            int i11 = 0;
            while (true) {
                C4885b[] c4885bArr = c4912m0.f19862c;
                if (i11 >= c4885bArr.length) {
                    break;
                }
                C4882a c4882aM23104f = c4885bArr[i11].m23104f(this);
                if (m23245N0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i11 + " (index " + c4882aM23104f.f19647v + "): " + c4882aM23104f);
                    PrintWriter printWriter = new PrintWriter(new C4938z0("FragmentManager"));
                    c4882aM23104f.m23090y("  ", printWriter, false);
                    printWriter.close();
                }
                this.f19810d.add(c4882aM23104f);
                i11++;
            }
        } else {
            this.f19810d = new ArrayList<>();
        }
        this.f19817k.set(c4912m0.f19863d);
        String str4 = c4912m0.f19864e;
        if (str4 != null) {
            ComponentCallbacksC4919q componentCallbacksC4919qM23331k0 = m23331k0(str4);
            this.f19787A = componentCallbacksC4919qM23331k0;
            m23291Q(componentCallbacksC4919qM23331k0);
        }
        ArrayList<String> arrayList2 = c4912m0.f19865f;
        if (arrayList2 != null) {
            for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                this.f19818l.put(arrayList2.get(i12), c4912m0.f19866g.get(i12));
            }
        }
        this.f19795I = new ArrayDeque<>(c4912m0.f19867h);
    }

    /* JADX INFO: renamed from: o */
    public int m23342o() {
        return this.f19817k.getAndIncrement();
    }

    /* JADX INFO: renamed from: o0 */
    public ComponentCallbacksC4919q m23343o0(@NonNull String str) {
        return this.f19809c.m23581i(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public void m23344p(@NonNull AbstractC4883a0<?> abstractC4883a0, @NonNull AbstractC4933x abstractC4933x, ComponentCallbacksC4919q componentCallbacksC4919q) {
        String str;
        if (this.f19830x != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f19830x = abstractC4883a0;
        this.f19831y = abstractC4933x;
        this.f19832z = componentCallbacksC4919q;
        if (componentCallbacksC4919q != null) {
            m23336m(new h(componentCallbacksC4919q));
        } else if (abstractC4883a0 instanceof InterfaceC4916o0) {
            m23336m((InterfaceC4916o0) abstractC4883a0);
        }
        if (this.f19832z != null) {
            m23262A1();
        }
        if (abstractC4883a0 instanceof InterfaceC3989r0) {
            InterfaceC3989r0 interfaceC3989r0 = (InterfaceC3989r0) abstractC4883a0;
            C3985p0 c3985p0Mo20180P = interfaceC3989r0.mo20180P();
            this.f19813g = c3985p0Mo20180P;
            InterfaceC0716s interfaceC0716s = interfaceC3989r0;
            if (componentCallbacksC4919q != null) {
                interfaceC0716s = componentCallbacksC4919q;
            }
            c3985p0Mo20180P.m20216d(interfaceC0716s, this.f19816j);
        }
        if (componentCallbacksC4919q != null) {
            this.f19804R = componentCallbacksC4919q.f19952v.m23361v0(componentCallbacksC4919q);
        } else if (abstractC4883a0 instanceof InterfaceC0683c1) {
            this.f19804R = C4914n0.m23393k(((InterfaceC0683c1) abstractC4883a0).mo3632w());
        } else {
            this.f19804R = new C4914n0(false);
        }
        this.f19804R.m23404p(m23300U0());
        this.f19809c.m23571A(this.f19804R);
        Object obj = this.f19830x;
        if ((obj instanceof InterfaceC4072i) && componentCallbacksC4919q == null) {
            C4069f c4069fMo20176A = ((InterfaceC4072i) obj).mo20176A();
            c4069fMo20176A.m20400c("android:support:fragments", new C4069f.b() { // from class: f4.i0
                @Override // p095e5.C4069f.b
                /* JADX INFO: renamed from: a */
                public final Bundle mo3717a() {
                    return this.f19777a.m23345p1();
                }
            });
            Bundle bundleM20398a = c4069fMo20176A.m20398a("android:support:fragments");
            if (bundleM20398a != null) {
                m23341n1(bundleM20398a);
            }
        }
        Object obj2 = this.f19830x;
        if (obj2 instanceof InterfaceC5481h) {
            AbstractC5480g abstractC5480gMo20197q = ((InterfaceC5481h) obj2).getActivityResultRegistry();
            if (componentCallbacksC4919q != null) {
                str = componentCallbacksC4919q.f19936f + ":";
            } else {
                str = BuildConfig.FLAVOR;
            }
            String str2 = "FragmentManager:" + str;
            this.f19792F = abstractC5480gMo20197q.m24972o(str2 + "StartActivityForResult", new C6070i(), new i());
            this.f19793G = abstractC5480gMo20197q.m24972o(str2 + "StartIntentSenderForResult", new k(), new j());
            this.f19794H = abstractC5480gMo20197q.m24972o(str2 + "RequestPermissions", new C6068g(), new a());
        }
        Object obj3 = this.f19830x;
        if (obj3 instanceof InterfaceC7421e) {
            ((InterfaceC7421e) obj3).mo20191f0(this.f19824r);
        }
        Object obj4 = this.f19830x;
        if (obj4 instanceof InterfaceC7422f) {
            ((InterfaceC7422f) obj4).mo20188c0(this.f19825s);
        }
        Object obj5 = this.f19830x;
        if (obj5 instanceof InterfaceC6960o) {
            ((InterfaceC6960o) obj5).mo20189d0(this.f19826t);
        }
        Object obj6 = this.f19830x;
        if (obj6 instanceof InterfaceC6961p) {
            ((InterfaceC6961p) obj6).mo20199z(this.f19827u);
        }
        Object obj7 = this.f19830x;
        if ((obj7 instanceof InterfaceC0399o) && componentCallbacksC4919q == null) {
            ((InterfaceC0399o) obj7).mo1168l0(this.f19828v);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: p1 */
    public Bundle m23345p1() {
        C4885b[] c4885bArr;
        Bundle bundle = new Bundle();
        m23349r0();
        m23315c0();
        m23321f0(true);
        this.f19797K = true;
        this.f19804R.m23404p(true);
        ArrayList<String> arrayListM23597y = this.f19809c.m23597y();
        HashMap<String, Bundle> mapM23585m = this.f19809c.m23585m();
        if (!mapM23585m.isEmpty()) {
            ArrayList<String> arrayListM23598z = this.f19809c.m23598z();
            int size = this.f19810d.size();
            if (size > 0) {
                c4885bArr = new C4885b[size];
                for (int i10 = 0; i10 < size; i10++) {
                    c4885bArr[i10] = new C4885b(this.f19810d.get(i10));
                    if (m23245N0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i10 + ": " + this.f19810d.get(i10));
                    }
                }
            } else {
                c4885bArr = null;
            }
            C4912m0 c4912m0 = new C4912m0();
            c4912m0.f19860a = arrayListM23597y;
            c4912m0.f19861b = arrayListM23598z;
            c4912m0.f19862c = c4885bArr;
            c4912m0.f19863d = this.f19817k.get();
            ComponentCallbacksC4919q componentCallbacksC4919q = this.f19787A;
            if (componentCallbacksC4919q != null) {
                c4912m0.f19864e = componentCallbacksC4919q.f19936f;
            }
            c4912m0.f19865f.addAll(this.f19818l.keySet());
            c4912m0.f19866g.addAll(this.f19818l.values());
            c4912m0.f19867h = new ArrayList<>(this.f19795I);
            bundle.putParcelable("state", c4912m0);
            for (String str : this.f19819m.keySet()) {
                bundle.putBundle("result_" + str, this.f19819m.get(str));
            }
            for (String str2 : mapM23585m.keySet()) {
                bundle.putBundle("fragment_" + str2, mapM23585m.get(str2));
            }
        } else if (m23245N0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: q */
    public void m23346q(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (m23245N0(2)) {
            Log.v("FragmentManager", "attach: " + componentCallbacksC4919q);
        }
        if (componentCallbacksC4919q.f19904D) {
            componentCallbacksC4919q.f19904D = false;
            if (componentCallbacksC4919q.f19942l) {
                return;
            }
            this.f19809c.m23573a(componentCallbacksC4919q);
            if (m23245N0(2)) {
                Log.v("FragmentManager", "add from attach: " + componentCallbacksC4919q);
            }
            if (m23288O0(componentCallbacksC4919q)) {
                this.f19796J = true;
            }
        }
    }

    /* JADX INFO: renamed from: q1 */
    public void m23347q1() {
        synchronized (this.f19807a) {
            try {
                if (this.f19807a.size() == 1) {
                    this.f19830x.getHandler().removeCallbacks(this.f19806T);
                    this.f19830x.getHandler().post(this.f19806T);
                    m23262A1();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public AbstractC4926t0 m23348r() {
        return new C4882a(this);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m23349r0() {
        Iterator<AbstractC4890c1> it = m23369y().iterator();
        while (it.hasNext()) {
            it.next().m23133r();
        }
    }

    /* JADX INFO: renamed from: r1 */
    public void m23350r1(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, boolean z10) {
        ViewGroup viewGroupM23367x0 = m23367x0(componentCallbacksC4919q);
        if (viewGroupM23367x0 == null || !(viewGroupM23367x0 instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupM23367x0).setDrawDisappearingViewsLast(!z10);
    }

    /* JADX INFO: renamed from: s */
    public void m23351s() {
        if (m23245N0(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + this.f19814h);
        }
        C4882a c4882a = this.f19814h;
        if (c4882a != null) {
            c4882a.f19646u = false;
            c4882a.m23087v();
            this.f19814h.m23607p(true, new Runnable() { // from class: f4.j0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4908k0.m23248c(this.f19781a);
                }
            });
            this.f19814h.mo23079g();
            this.f19815i = true;
            m23328j0();
            this.f19815i = false;
            this.f19814h = null;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public Set<ComponentCallbacksC4919q> m23352s0(@NonNull C4882a c4882a) {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < c4882a.f20027c.size(); i10++) {
            ComponentCallbacksC4919q componentCallbacksC4919q = c4882a.f20027c.get(i10).f20045b;
            if (componentCallbacksC4919q != null && c4882a.f20033i) {
                hashSet.add(componentCallbacksC4919q);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: s1 */
    public final void m23353s1(@NonNull String str, @NonNull Bundle bundle) {
        n nVar = this.f19820n.get(str);
        if (nVar == null || !nVar.m23385b(AbstractC0702l.b.STARTED)) {
            this.f19819m.put(str, bundle);
        } else {
            nVar.mo23384a(str, bundle);
        }
        if (m23245N0(2)) {
            Log.v("FragmentManager", "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m23354t() {
        boolean zM23288O0 = false;
        for (ComponentCallbacksC4919q componentCallbacksC4919q : this.f19809c.m23584l()) {
            if (componentCallbacksC4919q != null) {
                zM23288O0 = m23288O0(componentCallbacksC4919q);
            }
            if (zM23288O0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m23355t0(@NonNull ArrayList<C4882a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        synchronized (this.f19807a) {
            if (this.f19807a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f19807a.size();
                boolean zMo23078a = false;
                for (int i10 = 0; i10 < size; i10++) {
                    zMo23078a |= this.f19807a.get(i10).mo23078a(arrayList, arrayList2);
                }
                this.f19807a.clear();
                this.f19830x.getHandler().removeCallbacks(this.f19806T);
                return zMo23078a;
            } catch (Throwable th2) {
                this.f19807a.clear();
                this.f19830x.getHandler().removeCallbacks(this.f19806T);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final void m23356t1(@NonNull String str, @NonNull InterfaceC0716s interfaceC0716s, @NonNull InterfaceC4918p0 interfaceC4918p0) {
        AbstractC0702l abstractC0702lMo3649a = interfaceC0716s.mo3649a();
        if (abstractC0702lMo3649a.getState() == AbstractC0702l.b.DESTROYED) {
            return;
        }
        g gVar = new g(str, interfaceC4918p0, abstractC0702lMo3649a);
        n nVarPut = this.f19820n.put(str, new n(abstractC0702lMo3649a, interfaceC4918p0, gVar));
        if (nVarPut != null) {
            nVarPut.m23386c();
        }
        if (m23245N0(2)) {
            Log.v("FragmentManager", "Setting FragmentResultListener with key " + str + " lifecycleOwner " + abstractC0702lMo3649a + " and listener " + interfaceC4918p0);
        }
        abstractC0702lMo3649a.mo3678a(gVar);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(Barcode.FORMAT_ITF);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f19832z;
        if (componentCallbacksC4919q != null) {
            sb2.append(componentCallbacksC4919q.getClass().getSimpleName());
            sb2.append("{");
            sb2.append(Integer.toHexString(System.identityHashCode(this.f19832z)));
            sb2.append("}");
        } else {
            AbstractC4883a0<?> abstractC4883a0 = this.f19830x;
            if (abstractC4883a0 != null) {
                sb2.append(abstractC4883a0.getClass().getSimpleName());
                sb2.append("{");
                sb2.append(Integer.toHexString(System.identityHashCode(this.f19830x)));
                sb2.append("}");
            } else {
                sb2.append("null");
            }
        }
        sb2.append("}}");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m23357u() {
        if (m23300U0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    /* JADX INFO: renamed from: u0 */
    public int m23358u0() {
        return this.f19810d.size() + (this.f19814h != null ? 1 : 0);
    }

    /* JADX INFO: renamed from: u1 */
    public void m23359u1(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull AbstractC0702l.b bVar) {
        if (componentCallbacksC4919q.equals(m23331k0(componentCallbacksC4919q.f19936f)) && (componentCallbacksC4919q.f19953w == null || componentCallbacksC4919q.f19952v == this)) {
            componentCallbacksC4919q.f19921U = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + componentCallbacksC4919q + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: v */
    public final void m23360v() {
        this.f19808b = false;
        this.f19802P.clear();
        this.f19801O.clear();
    }

    @NonNull
    /* JADX INFO: renamed from: v0 */
    public final C4914n0 m23361v0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        return this.f19804R.m23399j(componentCallbacksC4919q);
    }

    /* JADX INFO: renamed from: v1 */
    public void m23362v1(ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (componentCallbacksC4919q == null || (componentCallbacksC4919q.equals(m23331k0(componentCallbacksC4919q.f19936f)) && (componentCallbacksC4919q.f19953w == null || componentCallbacksC4919q.f19952v == this))) {
            ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f19787A;
            this.f19787A = componentCallbacksC4919q;
            m23291Q(componentCallbacksC4919q2);
            m23291Q(this.f19787A);
            return;
        }
        throw new IllegalArgumentException("Fragment " + componentCallbacksC4919q + " is not an active fragment of FragmentManager " + this);
    }

    /* JADX INFO: renamed from: w */
    public final void m23363w() {
        boolean zM23402n;
        AbstractC4883a0<?> abstractC4883a0 = this.f19830x;
        if (abstractC4883a0 instanceof InterfaceC0683c1) {
            zM23402n = this.f19809c.m23588p().m23402n();
        } else {
            zM23402n = abstractC4883a0.getContext() instanceof Activity ? !((Activity) this.f19830x.getContext()).isChangingConfigurations() : true;
        }
        if (zM23402n) {
            Iterator<C4888c> it = this.f19818l.values().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().f19672a.iterator();
                while (it2.hasNext()) {
                    this.f19809c.m23588p().m23396g(it2.next(), false);
                }
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: w0 */
    public AbstractC4933x m23364w0() {
        return this.f19831y;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m23365w1(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        ViewGroup viewGroupM23367x0 = m23367x0(componentCallbacksC4919q);
        if (viewGroupM23367x0 == null || componentCallbacksC4919q.m23537x() + componentCallbacksC4919q.m23431B() + componentCallbacksC4919q.m23460N() + componentCallbacksC4919q.m23462O() <= 0) {
            return;
        }
        if (viewGroupM23367x0.getTag(C4062b.f17032c) == null) {
            viewGroupM23367x0.setTag(C4062b.f17032c, componentCallbacksC4919q);
        }
        ((ComponentCallbacksC4919q) viewGroupM23367x0.getTag(C4062b.f17032c)).m23475T1(componentCallbacksC4919q.m23458M());
    }

    /* JADX INFO: renamed from: x */
    public final void m23366x(@NonNull String str) {
        this.f19819m.remove(str);
        if (m23245N0(2)) {
            Log.v("FragmentManager", "Clearing fragment result with key " + str);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final ViewGroup m23367x0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        ViewGroup viewGroup = componentCallbacksC4919q.f19910J;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (componentCallbacksC4919q.f19901A > 0 && this.f19831y.mo23093e()) {
            View viewMo23092d = this.f19831y.mo23092d(componentCallbacksC4919q.f19901A);
            if (viewMo23092d instanceof ViewGroup) {
                return (ViewGroup) viewMo23092d;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: x1 */
    public void m23368x1(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        if (m23245N0(2)) {
            Log.v("FragmentManager", "show: " + componentCallbacksC4919q);
        }
        if (componentCallbacksC4919q.f19903C) {
            componentCallbacksC4919q.f19903C = false;
            componentCallbacksC4919q.f19917Q = !componentCallbacksC4919q.f19917Q;
        }
    }

    /* JADX INFO: renamed from: y */
    public final Set<AbstractC4890c1> m23369y() {
        HashSet hashSet = new HashSet();
        Iterator<C4922r0> it = this.f19809c.m23583k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().m23560k().f19910J;
            if (viewGroup != null) {
                hashSet.add(AbstractC4890c1.m23115v(viewGroup, m23272F0()));
            }
        }
        return hashSet;
    }

    @NonNull
    /* JADX INFO: renamed from: y0 */
    public C4937z m23370y0() {
        C4937z c4937z = this.f19788B;
        if (c4937z != null) {
            return c4937z;
        }
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f19832z;
        return componentCallbacksC4919q != null ? componentCallbacksC4919q.f19952v.m23370y0() : this.f19789C;
    }

    /* JADX INFO: renamed from: y1 */
    public final void m23371y1() {
        Iterator<C4922r0> it = this.f19809c.m23583k().iterator();
        while (it.hasNext()) {
            m23310Z0(it.next());
        }
    }

    /* JADX INFO: renamed from: z */
    public Set<AbstractC4890c1> m23372z(@NonNull ArrayList<C4882a> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            ArrayList<AbstractC4926t0.a> arrayList2 = arrayList.get(i10).f20027c;
            int size = arrayList2.size();
            int i12 = 0;
            while (i12 < size) {
                AbstractC4926t0.a aVar = arrayList2.get(i12);
                i12++;
                ComponentCallbacksC4919q componentCallbacksC4919q = aVar.f20045b;
                if (componentCallbacksC4919q != null && (viewGroup = componentCallbacksC4919q.f19910J) != null) {
                    hashSet.add(AbstractC4890c1.m23114u(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    @NonNull
    /* JADX INFO: renamed from: z0 */
    public List<ComponentCallbacksC4919q> m23373z0() {
        return this.f19809c.m23587o();
    }

    /* JADX INFO: renamed from: z1 */
    public final void m23374z1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new C4938z0("FragmentManager"));
        AbstractC4883a0<?> abstractC4883a0 = this.f19830x;
        if (abstractC4883a0 != null) {
            try {
                abstractC4883a0.mo23098k("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e10) {
                Log.e("FragmentManager", "Failed dumping state", e10);
                throw runtimeException;
            }
        }
        try {
            m23313b0("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e11) {
            Log.e("FragmentManager", "Failed dumping state", e11);
            throw runtimeException;
        }
    }

    /* JADX INFO: renamed from: f4.k0$m */
    @SuppressLint({"BanParcelableUsage"})
    public static class m implements Parcelable {
        public static final Parcelable.Creator<m> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public String f19847a;

        /* JADX INFO: renamed from: b */
        public int f19848b;

        /* JADX INFO: renamed from: f4.k0$m$a */
        public class a implements Parcelable.Creator<m> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public m createFromParcel(Parcel parcel) {
                return new m(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public m[] newArray(int i10) {
                return new m[i10];
            }
        }

        public m(@NonNull String str, int i10) {
            this.f19847a = str;
            this.f19848b = i10;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f19847a);
            parcel.writeInt(this.f19848b);
        }

        public m(@NonNull Parcel parcel) {
            this.f19847a = parcel.readString();
            this.f19848b = parcel.readInt();
        }
    }
}
