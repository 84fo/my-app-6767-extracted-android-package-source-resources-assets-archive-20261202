package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import androidx.annotation.NonNull;
import p093e3.ExecutorC4037n;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: androidx.profileinstaller.ProfileInstallReceiver$a */
    public class C0732a implements C0737c.c {
        public C0732a() {
        }

        @Override // androidx.profileinstaller.C0737c.c
        /* JADX INFO: renamed from: a */
        public void mo3767a(int i10, Object obj) {
            C0737c.f3120b.mo3767a(i10, obj);
            ProfileInstallReceiver.this.setResultCode(i10);
        }

        @Override // androidx.profileinstaller.C0737c.c
        /* JADX INFO: renamed from: b */
        public void mo3768b(int i10, Object obj) {
            C0737c.f3120b.mo3768b(i10, obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3765a(int i10, @NonNull C0737c.c cVar) {
        Process.sendSignal(i10, 10);
        cVar.mo3767a(12, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m3766b(@NonNull C0737c.c cVar) {
        m3765a(Process.myPid(), cVar);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            C0737c.m3802j(context, new ExecutorC4037n(), new C0732a(), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if ("WRITE_SKIP_FILE".equals(string)) {
                    C0737c.m3803k(context, new ExecutorC4037n(), new C0732a());
                    return;
                } else {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        C0737c.m3795c(context, new ExecutorC4037n(), new C0732a());
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            m3766b(new C0732a());
            return;
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        C0732a c0732a = new C0732a();
        if ("DROP_SHADER_CACHE".equals(string2)) {
            C0735a.m3777b(context, c0732a);
        } else if ("SAVE_PROFILE".equals(string2)) {
            m3765a(extras.getInt("EXTRA_PID", Process.myPid()), c0732a);
        } else {
            c0732a.mo3767a(16, null);
        }
    }
}
