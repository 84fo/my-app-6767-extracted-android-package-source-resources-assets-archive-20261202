package p371q;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0226d;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.view.menu.C0229g;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: q.r0 */
/* JADX INFO: loaded from: classes.dex */
public class C10193r0 extends C10189p0 implements InterfaceC10191q0 {

    /* JADX INFO: renamed from: J */
    public static Method f38369J;

    /* JADX INFO: renamed from: I */
    public InterfaceC10191q0 f38370I;

    /* JADX INFO: renamed from: q.r0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m40809a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        /* JADX INFO: renamed from: b */
        public static void m40810b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: renamed from: q.r0$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static void m40811a(PopupWindow popupWindow, boolean z10) {
            popupWindow.setTouchModal(z10);
        }
    }

    /* JADX INFO: renamed from: q.r0$c */
    public static class c extends C10183m0 {

        /* JADX INFO: renamed from: n */
        public final int f38371n;

        /* JADX INFO: renamed from: o */
        public final int f38372o;

        /* JADX INFO: renamed from: p */
        public InterfaceC10191q0 f38373p;

        /* JADX INFO: renamed from: q */
        public MenuItem f38374q;

        public c(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f38371n = 21;
                this.f38372o = 22;
            } else {
                this.f38371n = 22;
                this.f38372o = 21;
            }
        }

        @Override // p371q.C10183m0
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ int mo40719d(int i10, int i11, int i12, int i13, int i14) {
            return super.mo40719d(i10, i11, i12, i13, i14);
        }

        @Override // p371q.C10183m0
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ boolean mo40720e(MotionEvent motionEvent, int i10) {
            return super.mo40720e(motionEvent, i10);
        }

        @Override // p371q.C10183m0, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // p371q.C10183m0, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // p371q.C10183m0, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // p371q.C10183m0, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // p371q.C10183m0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            C0226d c0226d;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.f38373p != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    c0226d = (C0226d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    c0226d = (C0226d) adapter;
                    headersCount = 0;
                }
                C0229g item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= c0226d.getCount()) ? null : c0226d.getItem(i10);
                MenuItem menuItem = this.f38374q;
                if (menuItem != item) {
                    C0227e c0227eM863b = c0226d.m863b();
                    if (menuItem != null) {
                        this.f38373p.mo856n(c0227eM863b, menuItem);
                    }
                    this.f38374q = item;
                    if (item != null) {
                        this.f38373p.mo855d(c0227eM863b, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.f38371n) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.f38372o) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (C0226d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C0226d) adapter).m863b().m901e(false);
            return true;
        }

        @Override // p371q.C10183m0, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(InterfaceC10191q0 interfaceC10191q0) {
            this.f38373p = interfaceC10191q0;
        }

        @Override // p371q.C10183m0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f38369J = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public C10193r0(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    /* JADX INFO: renamed from: R */
    public void m40805R(Object obj) {
        a.m40809a(this.f38328F, (Transition) obj);
    }

    /* JADX INFO: renamed from: S */
    public void m40806S(Object obj) {
        a.m40810b(this.f38328F, (Transition) obj);
    }

    /* JADX INFO: renamed from: T */
    public void m40807T(InterfaceC10191q0 interfaceC10191q0) {
        this.f38370I = interfaceC10191q0;
    }

    /* JADX INFO: renamed from: U */
    public void m40808U(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            b.m40811a(this.f38328F, z10);
            return;
        }
        Method method = f38369J;
        if (method != null) {
            try {
                method.invoke(this.f38328F, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }

    @Override // p371q.InterfaceC10191q0
    /* JADX INFO: renamed from: d */
    public void mo855d(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
        InterfaceC10191q0 interfaceC10191q0 = this.f38370I;
        if (interfaceC10191q0 != null) {
            interfaceC10191q0.mo855d(c0227e, menuItem);
        }
    }

    @Override // p371q.InterfaceC10191q0
    /* JADX INFO: renamed from: n */
    public void mo856n(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
        InterfaceC10191q0 interfaceC10191q0 = this.f38370I;
        if (interfaceC10191q0 != null) {
            interfaceC10191q0.mo856n(c0227e, menuItem);
        }
    }

    @Override // p371q.C10189p0
    @NonNull
    /* JADX INFO: renamed from: r */
    public C10183m0 mo40792r(Context context, boolean z10) {
        c cVar = new c(context, z10);
        cVar.setHoverListener(this);
        return cVar;
    }
}
