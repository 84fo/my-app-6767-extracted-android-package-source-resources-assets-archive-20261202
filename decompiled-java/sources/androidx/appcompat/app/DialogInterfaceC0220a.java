package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import p183i.C6366a;
import p204j.DialogC6700l;

/* JADX INFO: renamed from: androidx.appcompat.app.a */
/* JADX INFO: loaded from: classes.dex */
public class DialogInterfaceC0220a extends DialogC6700l implements DialogInterface {

    /* JADX INFO: renamed from: g */
    public final AlertController f823g;

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final AlertController.C0217b f824a;

        /* JADX INFO: renamed from: b */
        public final int f825b;

        public a(@NonNull Context context) {
            this(context, DialogInterfaceC0220a.m777r(context, 0));
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public DialogInterfaceC0220a m784a() {
            DialogInterfaceC0220a dialogInterfaceC0220a = new DialogInterfaceC0220a(this.f824a.f784a, this.f825b);
            this.f824a.m775a(dialogInterfaceC0220a.f823g);
            dialogInterfaceC0220a.setCancelable(this.f824a.f801r);
            if (this.f824a.f801r) {
                dialogInterfaceC0220a.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0220a.setOnCancelListener(this.f824a.f802s);
            dialogInterfaceC0220a.setOnDismissListener(this.f824a.f803t);
            DialogInterface.OnKeyListener onKeyListener = this.f824a.f804u;
            if (onKeyListener != null) {
                dialogInterfaceC0220a.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0220a;
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public Context m785b() {
            return this.f824a.f784a;
        }

        /* JADX INFO: renamed from: c */
        public a m786c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0217b c0217b = this.f824a;
            c0217b.f806w = listAdapter;
            c0217b.f807x = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m787d(boolean z10) {
            this.f824a.f801r = z10;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m788e(View view) {
            this.f824a.f790g = view;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m789f(Drawable drawable) {
            this.f824a.f787d = drawable;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m790g(int i10) {
            AlertController.C0217b c0217b = this.f824a;
            c0217b.f791h = c0217b.f784a.getText(i10);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public a m791h(CharSequence charSequence) {
            this.f824a.f791h = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m792i(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0217b c0217b = this.f824a;
            c0217b.f795l = c0217b.f784a.getText(i10);
            this.f824a.f797n = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m793j(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0217b c0217b = this.f824a;
            c0217b.f798o = c0217b.f784a.getText(i10);
            this.f824a.f800q = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a m794k(DialogInterface.OnDismissListener onDismissListener) {
            this.f824a.f803t = onDismissListener;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public a m795l(DialogInterface.OnKeyListener onKeyListener) {
            this.f824a.f804u = onKeyListener;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public a m796m(int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0217b c0217b = this.f824a;
            c0217b.f792i = c0217b.f784a.getText(i10);
            this.f824a.f794k = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public a m797n(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0217b c0217b = this.f824a;
            c0217b.f792i = charSequence;
            c0217b.f794k = onClickListener;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public a m798o(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.C0217b c0217b = this.f824a;
            c0217b.f806w = listAdapter;
            c0217b.f807x = onClickListener;
            c0217b.f777I = i10;
            c0217b.f776H = true;
            return this;
        }

        /* JADX INFO: renamed from: p */
        public a m799p(int i10) {
            AlertController.C0217b c0217b = this.f824a;
            c0217b.f789f = c0217b.f784a.getText(i10);
            return this;
        }

        /* JADX INFO: renamed from: q */
        public a m800q(CharSequence charSequence) {
            this.f824a.f789f = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public DialogInterfaceC0220a m801r() {
            DialogInterfaceC0220a dialogInterfaceC0220aM784a = m784a();
            dialogInterfaceC0220aM784a.show();
            return dialogInterfaceC0220aM784a;
        }

        public a(@NonNull Context context, int i10) {
            this.f824a = new AlertController.C0217b(new ContextThemeWrapper(context, DialogInterfaceC0220a.m777r(context, i10)));
            this.f825b = i10;
        }
    }

    public DialogInterfaceC0220a(@NonNull Context context, int i10) {
        super(context, m777r(context, i10));
        this.f823g = new AlertController(getContext(), this, getWindow());
    }

    /* JADX INFO: renamed from: r */
    public static int m777r(@NonNull Context context, int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C6366a.f24276p, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // p204j.DialogC6700l, p089e.DialogC3998w, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f823g.m754f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f823g.m755g(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f823g.m756h(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    /* JADX INFO: renamed from: p */
    public Button m778p(int i10) {
        return this.f823g.m751c(i10);
    }

    /* JADX INFO: renamed from: q */
    public ListView m779q() {
        return this.f823g.m753e();
    }

    @Override // p204j.DialogC6700l, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f823g.m765q(charSequence);
    }

    /* JADX INFO: renamed from: t */
    public void m780t(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f823g.m759k(i10, charSequence, onClickListener, null, null);
    }

    /* JADX INFO: renamed from: u */
    public void m781u(CharSequence charSequence) {
        this.f823g.m763o(charSequence);
    }

    /* JADX INFO: renamed from: v */
    public void m782v(View view) {
        this.f823g.m767s(view);
    }

    /* JADX INFO: renamed from: w */
    public void m783w(View view, int i10, int i11, int i12, int i13) {
        this.f823g.m768t(view, i10, i11, i12, i13);
    }
}
