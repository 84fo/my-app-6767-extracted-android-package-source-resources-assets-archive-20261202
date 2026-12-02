package com.google.android.gms.games.internal.p049v2.appshortcuts;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.games.internal.p049v2.appshortcuts.PlayGamesAppShortcutsActivity;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import gb.AbstractC5838o1;
import gb.AbstractC5850s1;
import gb.C5823k1;
import gb.HandlerC5864x0;
import java.util.List;
import la.C7513h;
import la.C7521p;
import la.C7522q;
import la.C7524s;
import p100ea.C4150s;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7954q;
import p457tb.C11292k;

/* JADX INFO: loaded from: classes.dex */
public final class PlayGamesAppShortcutsActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public Intent f8183a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m9877a() {
        startActivityForResult(this.f8183a, 1005000001);
        finish();
        System.exit(0);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, @NonNull Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 != 1005000000) {
            return;
        }
        if (i11 != -1) {
            finish();
        } else {
            new HandlerC5864x0(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: la.x
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f28752a.m9877a();
                }
            }, 50L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x0048 A[SYNTHETIC] */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Intent intentAddFlags;
        super.onCreate(bundle);
        final C7522q c7522qM31249a = C7524s.m31249a(this, PlayGamesAppShortcutsActivity.class);
        if (c7522qM31249a == null) {
            finish();
            return;
        }
        String strZzb = c7522qM31249a.zzb();
        if (strZzb == null || strZzb.isEmpty()) {
            List<ResolveInfo> listQueryIntentActivities = getPackageManager().queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(getPackageName()), 795136);
            AbstractC5850s1 abstractC5850s1 = AbstractC5838o1.f22904b;
            C5823k1 c5823k1 = new C5823k1();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (activityInfo != null) {
                    int componentEnabledSetting = getPackageManager().getComponentEnabledSetting(new ComponentName(activityInfo.packageName, activityInfo.name));
                    if (componentEnabledSetting == 0) {
                        if (activityInfo.enabled) {
                            if (resolveInfo.activityInfo.exported) {
                                c5823k1.m26032d(resolveInfo);
                            }
                        }
                    } else if (componentEnabledSetting == 1) {
                        if (resolveInfo.activityInfo.exported) {
                            c5823k1.m26032d(resolveInfo);
                        }
                    }
                }
            }
            AbstractC5838o1 abstractC5838o1M26033e = c5823k1.m26033e();
            int size = abstractC5838o1M26033e.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    strZzb = null;
                    break;
                }
                ActivityInfo activityInfo2 = ((ResolveInfo) abstractC5838o1M26033e.get(i10)).activityInfo;
                i10++;
                if (activityInfo2 != null) {
                    strZzb = activityInfo2.name;
                    break;
                }
            }
        }
        if (strZzb == null || strZzb.isEmpty()) {
            intentAddFlags = null;
        } else {
            String packageName = getPackageName();
            intentAddFlags = new Intent().setComponent(new ComponentName(packageName, strZzb)).setPackage(packageName).addFlags(335577088);
        }
        if (intentAddFlags == null) {
            finish();
            return;
        }
        this.f8183a = intentAddFlags;
        final C7521p c7521p = new C7521p((Activity) this);
        Intent intent = getIntent();
        final C7513h c7513h = new C7513h(intent.getStringExtra("com.google.android.gms.games.EXTRA_APP_SHORTCUT_ID"), (PersistableBundle) intent.getParcelableExtra("com.google.android.gms.games.EXTRA_APP_SHORTCUT_EXTRAS"), null, Boolean.TRUE);
        c7521p.m31222z(AbstractC7966u.m32592c().m32601e(6745).m32600d(C4150s.f17157g).m32599c(false).m32598b(new InterfaceC7954q() { // from class: la.n
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p291m9.InterfaceC7954q
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                ((C7526u) ((C7525t) obj).getService()).m31251u2(new BinderC7517l(c7521p, (C11292k) obj2), c7522qM31249a, c7513h);
            }
        }).m32597a()).mo12258b(this, new OnCompleteListener() { // from class: la.y
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final /* synthetic */ void onComplete(Task task) {
                PlayGamesAppShortcutsActivity playGamesAppShortcutsActivity = this.f28753a;
                if (task.isSuccessful()) {
                    playGamesAppShortcutsActivity.startActivityForResult((Intent) task.getResult(), 1005000000);
                } else {
                    Log.e("PGShortcutsActivity", "Failed to access intent.", task.getException());
                    playGamesAppShortcutsActivity.finish();
                }
            }
        });
    }
}
