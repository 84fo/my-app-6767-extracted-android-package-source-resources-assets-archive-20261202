package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.appcompat.app.DialogInterfaceC0220a;
import p183i.C6372g;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.f */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceOnKeyListenerC0228f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC0231i.a {

    /* JADX INFO: renamed from: a */
    public C0227e f949a;

    /* JADX INFO: renamed from: b */
    public DialogInterfaceC0220a f950b;

    /* JADX INFO: renamed from: c */
    public C0225c f951c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0231i.a f952d;

    public DialogInterfaceOnKeyListenerC0228f(C0227e c0227e) {
        this.f949a = c0227e;
    }

    /* JADX INFO: renamed from: a */
    public void m925a() {
        DialogInterfaceC0220a dialogInterfaceC0220a = this.f950b;
        if (dialogInterfaceC0220a != null) {
            dialogInterfaceC0220a.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
    /* JADX INFO: renamed from: b */
    public void mo926b(@NonNull C0227e c0227e, boolean z10) {
        if (z10 || c0227e == this.f949a) {
            m925a();
        }
        InterfaceC0231i.a aVar = this.f952d;
        if (aVar != null) {
            aVar.mo926b(c0227e, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
    /* JADX INFO: renamed from: c */
    public boolean mo927c(@NonNull C0227e c0227e) {
        InterfaceC0231i.a aVar = this.f952d;
        if (aVar != null) {
            return aVar.mo927c(c0227e);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public void m928d(IBinder iBinder) {
        C0227e c0227e = this.f949a;
        DialogInterfaceC0220a.a aVar = new DialogInterfaceC0220a.a(c0227e.m917u());
        C0225c c0225c = new C0225c(aVar.m785b(), C6372g.f24410l);
        this.f951c = c0225c;
        c0225c.mo822d(this);
        this.f949a.m895b(this.f951c);
        aVar.m786c(this.f951c.m858a(), this);
        View viewM921y = c0227e.m921y();
        if (viewM921y != null) {
            aVar.m788e(viewM921y);
        } else {
            aVar.m789f(c0227e.m919w()).m800q(c0227e.m920x());
        }
        aVar.m795l(this);
        DialogInterfaceC0220a dialogInterfaceC0220aM784a = aVar.m784a();
        this.f950b = dialogInterfaceC0220aM784a;
        dialogInterfaceC0220aM784a.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f950b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f950b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f949a.m879M((C0229g) this.f951c.m858a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f951c.mo820b(this.f949a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f950b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f950b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f949a.m901e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f949a.performShortcut(i10, keyEvent, 0);
    }
}
