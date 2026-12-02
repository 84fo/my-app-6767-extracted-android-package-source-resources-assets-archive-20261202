package la;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import com.google.android.gms.games.internal.p049v2.appshortcuts.PlayGamesAppShortcutsActivity;
import com.google.android.gms.tasks.Task;
import gb.AbstractC5838o1;
import gb.AbstractC5850s1;
import gb.C5823k1;
import gb.C5856u1;
import gb.C5861w0;
import java.util.Iterator;
import java.util.List;
import p100ea.C4150s;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p457tb.C11292k;
import p457tb.C11296m;
import p457tb.InterfaceC11276c;
import p457tb.InterfaceC11284g;

/* JADX INFO: renamed from: la.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7509d extends C7510e {

    /* JADX INFO: renamed from: a */
    public final Context f28727a;

    public C7509d(Context context) {
        super(null);
        this.f28727a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ C7511f m31238d(AbstractC5838o1 abstractC5838o1, AbstractC5838o1 abstractC5838o2, Task task) {
        return task.isSuccessful() ? (C7511f) task.getResult() : m31239e(abstractC5838o1, abstractC5838o2);
    }

    /* JADX INFO: renamed from: e */
    public static C7511f m31239e(AbstractC5838o1 abstractC5838o1, AbstractC5838o1 abstractC5838o2) {
        return new C7511f(m31240f(abstractC5838o1), AbstractC5838o1.m26046f(), m31240f(abstractC5838o2), AbstractC5838o1.m26046f());
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC5838o1 m31240f(AbstractC5838o1 abstractC5838o1) {
        AbstractC5850s1 abstractC5850s1 = AbstractC5838o1.f22904b;
        C5823k1 c5823k1 = new C5823k1();
        int size = abstractC5838o1.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strZza = ((C7513h) abstractC5838o1.get(i10)).zza();
            if (strZza != null) {
                c5823k1.m26032d(strZza);
            }
        }
        return c5823k1.m26033e();
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC5838o1 m31241g(List list) {
        AbstractC5850s1 abstractC5850s1 = AbstractC5838o1.f22904b;
        C5823k1 c5823k1 = new C5823k1();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortcutInfo shortcutInfo = (ShortcutInfo) it.next();
            if (!shortcutInfo.isImmutable() && shortcutInfo.getId().startsWith("PLAY_GAMES_SERVICES_")) {
                c5823k1.m26032d(new C7513h(shortcutInfo.getId(), shortcutInfo.getExtras(), Boolean.valueOf(shortcutInfo.isPinned()), Boolean.valueOf(shortcutInfo.isEnabled())));
            }
        }
        return c5823k1.m26033e();
    }

    @Override // la.C7510e
    /* JADX INFO: renamed from: a */
    public final void mo31242a() {
        C5861w0.m26064a();
        new Thread(new Runnable() { // from class: la.c
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f28726a.m31243c();
            }
        }, "initialize-shortcuts").start();
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m31243c() {
        Task taskM44272f;
        Context context = this.f28727a;
        final ShortcutManager shortcutManager = (ShortcutManager) context.getSystemService(ShortcutManager.class);
        if (shortcutManager == null) {
            return;
        }
        final C7522q c7522qM31249a = C7524s.m31249a(context, PlayGamesAppShortcutsActivity.class);
        final AbstractC5838o1 abstractC5838o1M31241g = m31241g(shortcutManager.getDynamicShortcuts());
        final AbstractC5838o1 abstractC5838o1M31241g2 = m31241g(shortcutManager.getPinnedShortcuts());
        if (c7522qM31249a == null || c7522qM31249a.zza() <= 0) {
            taskM44272f = C11296m.m44272f(m31239e(abstractC5838o1M31241g, abstractC5838o1M31241g2));
        } else {
            final C7521p c7521p = new C7521p(context);
            taskM44272f = c7521p.m31222z(AbstractC7966u.m32592c().m32601e(6744).m32600d(C4150s.f17157g).m32599c(false).m32598b(new InterfaceC7954q() { // from class: la.o
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p291m9.InterfaceC7954q
                public final /* synthetic */ void accept(Object obj, Object obj2) {
                    ((C7526u) ((C7525t) obj).getService()).m31250t2(new BinderC7516k(c7521p, (C11292k) obj2), c7522qM31249a, abstractC5838o1M31241g, abstractC5838o1M31241g2);
                }
            }).m32597a()).mo12264h(C5856u1.m26063a(), new InterfaceC11276c() { // from class: la.b
                @Override // p457tb.InterfaceC11276c
                public final /* synthetic */ Object then(Task task) {
                    return C7509d.m31238d(abstractC5838o1M31241g, abstractC5838o1M31241g2, task);
                }
            });
        }
        taskM44272f.mo12262f(C5856u1.m26063a(), new InterfaceC11284g() { // from class: la.a
            @Override // p457tb.InterfaceC11284g
            public final /* synthetic */ void onSuccess(Object obj) {
                C7511f c7511f = (C7511f) obj;
                List<String> listZza = c7511f.zza();
                ShortcutManager shortcutManager2 = shortcutManager;
                if (listZza != null && !listZza.isEmpty()) {
                    shortcutManager2.removeDynamicShortcuts(listZza);
                }
                List<ShortcutInfo> listZzb = c7511f.zzb();
                if (listZzb != null && !listZzb.isEmpty()) {
                    shortcutManager2.addDynamicShortcuts(listZzb);
                }
                List<String> listM31245A3 = c7511f.m31245A3();
                if (listM31245A3 != null && !listM31245A3.isEmpty()) {
                    shortcutManager2.disableShortcuts(listM31245A3);
                }
                List<String> listZzd = c7511f.zzd();
                if (listZzd == null || listZzd.isEmpty()) {
                    return;
                }
                shortcutManager2.enableShortcuts(listZzd);
            }
        });
    }
}
