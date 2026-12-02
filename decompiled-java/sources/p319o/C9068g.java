package p319o;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.view.menu.C0229g;
import androidx.core.view.AbstractC0362b;
import androidx.core.view.C0403q;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p183i.C6375j;
import p352p.MenuItemC9813c;
import p371q.C10154b1;
import p371q.C10181l0;
import p406r2.InterfaceMenuC10581a;

/* JADX INFO: renamed from: o.g */
/* JADX INFO: loaded from: classes.dex */
public class C9068g extends MenuInflater {

    /* JADX INFO: renamed from: e */
    public static final Class<?>[] f34499e;

    /* JADX INFO: renamed from: f */
    public static final Class<?>[] f34500f;

    /* JADX INFO: renamed from: a */
    public final Object[] f34501a;

    /* JADX INFO: renamed from: b */
    public final Object[] f34502b;

    /* JADX INFO: renamed from: c */
    public Context f34503c;

    /* JADX INFO: renamed from: d */
    public Object f34504d;

    /* JADX INFO: renamed from: o.g$a */
    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c */
        public static final Class<?>[] f34505c = {MenuItem.class};

        /* JADX INFO: renamed from: a */
        public Object f34506a;

        /* JADX INFO: renamed from: b */
        public Method f34507b;

        public a(Object obj, String str) {
            this.f34506a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f34507b = cls.getMethod(str, f34505c);
            } catch (Exception e10) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e10);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f34507b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f34507b.invoke(this.f34506a, menuItem)).booleanValue();
                }
                this.f34507b.invoke(this.f34506a, menuItem);
                return true;
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: o.g$b */
    public class b {

        /* JADX INFO: renamed from: A */
        public AbstractC0362b f34508A;

        /* JADX INFO: renamed from: B */
        public CharSequence f34509B;

        /* JADX INFO: renamed from: C */
        public CharSequence f34510C;

        /* JADX INFO: renamed from: D */
        public ColorStateList f34511D = null;

        /* JADX INFO: renamed from: E */
        public PorterDuff.Mode f34512E = null;

        /* JADX INFO: renamed from: a */
        public Menu f34514a;

        /* JADX INFO: renamed from: b */
        public int f34515b;

        /* JADX INFO: renamed from: c */
        public int f34516c;

        /* JADX INFO: renamed from: d */
        public int f34517d;

        /* JADX INFO: renamed from: e */
        public int f34518e;

        /* JADX INFO: renamed from: f */
        public boolean f34519f;

        /* JADX INFO: renamed from: g */
        public boolean f34520g;

        /* JADX INFO: renamed from: h */
        public boolean f34521h;

        /* JADX INFO: renamed from: i */
        public int f34522i;

        /* JADX INFO: renamed from: j */
        public int f34523j;

        /* JADX INFO: renamed from: k */
        public CharSequence f34524k;

        /* JADX INFO: renamed from: l */
        public CharSequence f34525l;

        /* JADX INFO: renamed from: m */
        public int f34526m;

        /* JADX INFO: renamed from: n */
        public char f34527n;

        /* JADX INFO: renamed from: o */
        public int f34528o;

        /* JADX INFO: renamed from: p */
        public char f34529p;

        /* JADX INFO: renamed from: q */
        public int f34530q;

        /* JADX INFO: renamed from: r */
        public int f34531r;

        /* JADX INFO: renamed from: s */
        public boolean f34532s;

        /* JADX INFO: renamed from: t */
        public boolean f34533t;

        /* JADX INFO: renamed from: u */
        public boolean f34534u;

        /* JADX INFO: renamed from: v */
        public int f34535v;

        /* JADX INFO: renamed from: w */
        public int f34536w;

        /* JADX INFO: renamed from: x */
        public String f34537x;

        /* JADX INFO: renamed from: y */
        public String f34538y;

        /* JADX INFO: renamed from: z */
        public String f34539z;

        public b(Menu menu) {
            this.f34514a = menu;
            m37072h();
        }

        /* JADX INFO: renamed from: a */
        public void m37065a() {
            this.f34521h = true;
            m37073i(this.f34514a.add(this.f34515b, this.f34522i, this.f34523j, this.f34524k));
        }

        /* JADX INFO: renamed from: b */
        public SubMenu m37066b() {
            this.f34521h = true;
            SubMenu subMenuAddSubMenu = this.f34514a.addSubMenu(this.f34515b, this.f34522i, this.f34523j, this.f34524k);
            m37073i(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* JADX INFO: renamed from: c */
        public final char m37067c(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* JADX INFO: renamed from: d */
        public boolean m37068d() {
            return this.f34521h;
        }

        /* JADX INFO: renamed from: e */
        public final <T> T m37069e(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, C9068g.this.f34503c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e10) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m37070f(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = C9068g.this.f34503c.obtainStyledAttributes(attributeSet, C6375j.f24647q1);
            this.f34515b = typedArrayObtainStyledAttributes.getResourceId(C6375j.f24657s1, 0);
            this.f34516c = typedArrayObtainStyledAttributes.getInt(C6375j.f24667u1, 0);
            this.f34517d = typedArrayObtainStyledAttributes.getInt(C6375j.f24672v1, 0);
            this.f34518e = typedArrayObtainStyledAttributes.getInt(C6375j.f24677w1, 0);
            this.f34519f = typedArrayObtainStyledAttributes.getBoolean(C6375j.f24662t1, true);
            this.f34520g = typedArrayObtainStyledAttributes.getBoolean(C6375j.f24652r1, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: g */
        public void m37071g(AttributeSet attributeSet) {
            C10154b1 c10154b1M40544u = C10154b1.m40544u(C9068g.this.f34503c, attributeSet, C6375j.f24682x1);
            this.f34522i = c10154b1M40544u.m40559n(C6375j.f24443A1, 0);
            this.f34523j = (c10154b1M40544u.m40556k(C6375j.f24458D1, this.f34516c) & (-65536)) | (c10154b1M40544u.m40556k(C6375j.f24463E1, this.f34517d) & 65535);
            this.f34524k = c10154b1M40544u.m40561p(C6375j.f24468F1);
            this.f34525l = c10154b1M40544u.m40561p(C6375j.f24473G1);
            this.f34526m = c10154b1M40544u.m40559n(C6375j.f24687y1, 0);
            this.f34527n = m37067c(c10154b1M40544u.m40560o(C6375j.f24478H1));
            this.f34528o = c10154b1M40544u.m40556k(C6375j.f24513O1, Barcode.FORMAT_AZTEC);
            this.f34529p = m37067c(c10154b1M40544u.m40560o(C6375j.f24483I1));
            this.f34530q = c10154b1M40544u.m40556k(C6375j.f24533S1, Barcode.FORMAT_AZTEC);
            if (c10154b1M40544u.m40564s(C6375j.f24488J1)) {
                this.f34531r = c10154b1M40544u.m40546a(C6375j.f24488J1, false) ? 1 : 0;
            } else {
                this.f34531r = this.f34518e;
            }
            this.f34532s = c10154b1M40544u.m40546a(C6375j.f24448B1, false);
            this.f34533t = c10154b1M40544u.m40546a(C6375j.f24453C1, this.f34519f);
            this.f34534u = c10154b1M40544u.m40546a(C6375j.f24692z1, this.f34520g);
            this.f34535v = c10154b1M40544u.m40556k(C6375j.f24538T1, -1);
            this.f34539z = c10154b1M40544u.m40560o(C6375j.f24493K1);
            this.f34536w = c10154b1M40544u.m40559n(C6375j.f24498L1, 0);
            this.f34537x = c10154b1M40544u.m40560o(C6375j.f24508N1);
            String strM40560o = c10154b1M40544u.m40560o(C6375j.f24503M1);
            this.f34538y = strM40560o;
            boolean z10 = strM40560o != null;
            if (z10 && this.f34536w == 0 && this.f34537x == null) {
                this.f34508A = (AbstractC0362b) m37069e(strM40560o, C9068g.f34500f, C9068g.this.f34502b);
            } else {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f34508A = null;
            }
            this.f34509B = c10154b1M40544u.m40561p(C6375j.f24518P1);
            this.f34510C = c10154b1M40544u.m40561p(C6375j.f24543U1);
            if (c10154b1M40544u.m40564s(C6375j.f24528R1)) {
                this.f34512E = C10181l0.m40708e(c10154b1M40544u.m40556k(C6375j.f24528R1, -1), this.f34512E);
            } else {
                this.f34512E = null;
            }
            if (c10154b1M40544u.m40564s(C6375j.f24523Q1)) {
                this.f34511D = c10154b1M40544u.m40548c(C6375j.f24523Q1);
            } else {
                this.f34511D = null;
            }
            c10154b1M40544u.m40566x();
            this.f34521h = false;
        }

        /* JADX INFO: renamed from: h */
        public void m37072h() {
            this.f34515b = 0;
            this.f34516c = 0;
            this.f34517d = 0;
            this.f34518e = 0;
            this.f34519f = true;
            this.f34520g = true;
        }

        /* JADX INFO: renamed from: i */
        public final void m37073i(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f34532s).setVisible(this.f34533t).setEnabled(this.f34534u).setCheckable(this.f34531r >= 1).setTitleCondensed(this.f34525l).setIcon(this.f34526m);
            int i10 = this.f34535v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            if (this.f34539z != null) {
                if (C9068g.this.f34503c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(C9068g.this.m37063b(), this.f34539z));
            }
            if (this.f34531r >= 2) {
                if (menuItem instanceof C0229g) {
                    ((C0229g) menuItem).m950t(true);
                } else if (menuItem instanceof MenuItemC9813c) {
                    ((MenuItemC9813c) menuItem).m39221h(true);
                }
            }
            String str = this.f34537x;
            if (str != null) {
                menuItem.setActionView((View) m37069e(str, C9068g.f34499e, C9068g.this.f34501a));
                z10 = true;
            }
            int i11 = this.f34536w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            AbstractC0362b abstractC0362b = this.f34508A;
            if (abstractC0362b != null) {
                C0403q.m2386a(menuItem, abstractC0362b);
            }
            C0403q.m2388c(menuItem, this.f34509B);
            C0403q.m2392g(menuItem, this.f34510C);
            C0403q.m2387b(menuItem, this.f34527n, this.f34528o);
            C0403q.m2391f(menuItem, this.f34529p, this.f34530q);
            PorterDuff.Mode mode = this.f34512E;
            if (mode != null) {
                C0403q.m2390e(menuItem, mode);
            }
            ColorStateList colorStateList = this.f34511D;
            if (colorStateList != null) {
                C0403q.m2389d(menuItem, colorStateList);
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f34499e = clsArr;
        f34500f = clsArr;
    }

    public C9068g(Context context) {
        super(context);
        this.f34503c = context;
        Object[] objArr = {context};
        this.f34501a = objArr;
        this.f34502b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public final Object m37062a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m37062a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: b */
    public Object m37063b() {
        if (this.f34504d == null) {
            this.f34504d = m37062a(this.f34503c);
        }
        return this.f34504d;
    }

    /* JADX INFO: renamed from: c */
    public final void m37064c(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.m37072h();
                    } else if (name2.equals("item")) {
                        if (!bVar.m37068d()) {
                            AbstractC0362b abstractC0362b = bVar.f34508A;
                            if (abstractC0362b == null || !abstractC0362b.mo1112a()) {
                                bVar.m37065a();
                            } else {
                                bVar.m37066b();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.m37070f(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.m37071g(attributeSet);
                } else if (name3.equals("menu")) {
                    m37064c(xmlPullParser, attributeSet, bVar.m37066b());
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i10, Menu menu) {
        if (!(menu instanceof InterfaceMenuC10581a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z10 = false;
        try {
            try {
                layout = this.f34503c.getResources().getLayout(i10);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof C0227e) {
                    C0227e c0227e = (C0227e) menu;
                    if (c0227e.m872F()) {
                        c0227e.m902e0();
                        z10 = true;
                    }
                }
                m37064c(layout, attributeSetAsAttributeSet, menu);
                if (z10) {
                    ((C0227e) menu).m900d0();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z10) {
                ((C0227e) menu).m900d0();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
