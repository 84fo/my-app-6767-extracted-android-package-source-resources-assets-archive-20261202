package p580y2;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: y2.p */
/* JADX INFO: loaded from: classes.dex */
public class C13038p {

    /* JADX INFO: renamed from: a */
    public final AccessibilityNodeInfo f47729a;

    /* JADX INFO: renamed from: b */
    public int f47730b = -1;

    /* JADX INFO: renamed from: c */
    public int f47731c = -1;

    /* JADX INFO: renamed from: y2.p$a */
    public static class a {

        /* JADX INFO: renamed from: A */
        public static final a f47732A;

        /* JADX INFO: renamed from: B */
        public static final a f47733B;

        /* JADX INFO: renamed from: C */
        public static final a f47734C;

        /* JADX INFO: renamed from: D */
        public static final a f47735D;

        /* JADX INFO: renamed from: E */
        public static final a f47736E;

        /* JADX INFO: renamed from: F */
        public static final a f47737F;

        /* JADX INFO: renamed from: G */
        public static final a f47738G;

        /* JADX INFO: renamed from: H */
        public static final a f47739H;

        /* JADX INFO: renamed from: I */
        public static final a f47740I;

        /* JADX INFO: renamed from: J */
        public static final a f47741J;

        /* JADX INFO: renamed from: K */
        public static final a f47742K;

        /* JADX INFO: renamed from: L */
        public static final a f47743L;

        /* JADX INFO: renamed from: M */
        public static final a f47744M;

        /* JADX INFO: renamed from: N */
        public static final a f47745N;

        /* JADX INFO: renamed from: O */
        public static final a f47746O;

        /* JADX INFO: renamed from: P */
        public static final a f47747P;

        /* JADX INFO: renamed from: Q */
        public static final a f47748Q;

        /* JADX INFO: renamed from: R */
        public static final a f47749R;

        /* JADX INFO: renamed from: S */
        public static final a f47750S;

        /* JADX INFO: renamed from: T */
        public static final a f47751T;

        /* JADX INFO: renamed from: U */
        public static final a f47752U;

        /* JADX INFO: renamed from: V */
        public static final a f47753V;

        /* JADX INFO: renamed from: e */
        public static final a f47754e = new a(1, null);

        /* JADX INFO: renamed from: f */
        public static final a f47755f = new a(2, null);

        /* JADX INFO: renamed from: g */
        public static final a f47756g = new a(4, null);

        /* JADX INFO: renamed from: h */
        public static final a f47757h = new a(8, null);

        /* JADX INFO: renamed from: i */
        public static final a f47758i = new a(16, null);

        /* JADX INFO: renamed from: j */
        public static final a f47759j = new a(32, null);

        /* JADX INFO: renamed from: k */
        public static final a f47760k = new a(64, null);

        /* JADX INFO: renamed from: l */
        public static final a f47761l = new a(Barcode.FORMAT_ITF, null);

        /* JADX INFO: renamed from: m */
        public static final a f47762m = new a(Barcode.FORMAT_QR_CODE, (CharSequence) null, (Class<? extends InterfaceC13041s.a>) InterfaceC13041s.b.class);

        /* JADX INFO: renamed from: n */
        public static final a f47763n = new a(Barcode.FORMAT_UPC_A, (CharSequence) null, (Class<? extends InterfaceC13041s.a>) InterfaceC13041s.b.class);

        /* JADX INFO: renamed from: o */
        public static final a f47764o = new a(Barcode.FORMAT_UPC_E, (CharSequence) null, (Class<? extends InterfaceC13041s.a>) InterfaceC13041s.c.class);

        /* JADX INFO: renamed from: p */
        public static final a f47765p = new a(Barcode.FORMAT_PDF417, (CharSequence) null, (Class<? extends InterfaceC13041s.a>) InterfaceC13041s.c.class);

        /* JADX INFO: renamed from: q */
        public static final a f47766q = new a(Barcode.FORMAT_AZTEC, null);

        /* JADX INFO: renamed from: r */
        public static final a f47767r = new a(8192, null);

        /* JADX INFO: renamed from: s */
        public static final a f47768s = new a(16384, null);

        /* JADX INFO: renamed from: t */
        public static final a f47769t = new a(32768, null);

        /* JADX INFO: renamed from: u */
        public static final a f47770u = new a(65536, null);

        /* JADX INFO: renamed from: v */
        public static final a f47771v = new a(131072, (CharSequence) null, (Class<? extends InterfaceC13041s.a>) InterfaceC13041s.g.class);

        /* JADX INFO: renamed from: w */
        public static final a f47772w = new a(262144, null);

        /* JADX INFO: renamed from: x */
        public static final a f47773x = new a(524288, null);

        /* JADX INFO: renamed from: y */
        public static final a f47774y = new a(1048576, null);

        /* JADX INFO: renamed from: z */
        public static final a f47775z = new a(2097152, (CharSequence) null, (Class<? extends InterfaceC13041s.a>) InterfaceC13041s.h.class);

        /* JADX INFO: renamed from: a */
        public final Object f47776a;

        /* JADX INFO: renamed from: b */
        public final int f47777b;

        /* JADX INFO: renamed from: c */
        public final Class<? extends InterfaceC13041s.a> f47778c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC13041s f47779d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            f47732A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f47733B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, InterfaceC13041s.e.class);
            f47734C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f47735D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f47736E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f47737F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f47738G = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f47739H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f47740I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f47741J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f47742K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f47743L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, InterfaceC13041s.f.class);
            f47744M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, InterfaceC13041s.d.class);
            f47745N = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f47746O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f47747P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f47748Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f47749R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f47750S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f47751T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f47752U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f47753V = new a(i10 >= 34 ? d.m49809a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        /* JADX INFO: renamed from: a */
        public a m49801a(CharSequence charSequence, InterfaceC13041s interfaceC13041s) {
            return new a(null, this.f47777b, charSequence, interfaceC13041s, this.f47778c);
        }

        /* JADX INFO: renamed from: b */
        public int m49802b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f47776a).getId();
        }

        /* JADX INFO: renamed from: c */
        public CharSequence m49803c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f47776a).getLabel();
        }

        /* JADX INFO: renamed from: d */
        public boolean m49804d(View view, Bundle bundle) {
            if (this.f47779d == null) {
                return false;
            }
            Class<? extends InterfaceC13041s.a> cls = this.f47778c;
            InterfaceC13041s.a aVar = null;
            if (cls != null) {
                try {
                    InterfaceC13041s.a aVarNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
                    try {
                        aVarNewInstance.m49828a(bundle);
                        aVar = aVarNewInstance;
                    } catch (Exception e10) {
                        e = e10;
                        aVar = aVarNewInstance;
                        Class<? extends InterfaceC13041s.a> cls2 = this.f47778c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e);
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            }
            return this.f47779d.mo4937a(view, aVar);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f47776a;
            if (obj2 == null) {
                return aVar.f47776a == null;
            }
            return obj2.equals(aVar.f47776a);
        }

        public int hashCode() {
            Object obj = this.f47776a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strM49712g = C13038p.m49712g(this.f47777b);
            if (strM49712g.equals("ACTION_UNKNOWN") && m49803c() != null) {
                strM49712g = m49803c().toString();
            }
            sb2.append(strM49712g);
            return sb2.toString();
        }

        public a(int i10, CharSequence charSequence, InterfaceC13041s interfaceC13041s) {
            this(null, i10, charSequence, interfaceC13041s, null);
        }

        public a(Object obj) {
            this(obj, 0, null, null, null);
        }

        public a(int i10, CharSequence charSequence, Class<? extends InterfaceC13041s.a> cls) {
            this(null, i10, charSequence, null, cls);
        }

        public a(Object obj, int i10, CharSequence charSequence, InterfaceC13041s interfaceC13041s, Class<? extends InterfaceC13041s.a> cls) {
            this.f47777b = i10;
            this.f47779d = interfaceC13041s;
            if (obj == null) {
                this.f47776a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f47776a = obj;
            }
            this.f47778c = cls;
        }
    }

    /* JADX INFO: renamed from: y2.p$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static CharSequence m49805a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        /* JADX INFO: renamed from: b */
        public static void m49806b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: y2.p$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static String m49807a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m49808b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* JADX INFO: renamed from: y2.p$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static AccessibilityNodeInfo.AccessibilityAction m49809a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        /* JADX INFO: renamed from: b */
        public static void m49810b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        /* JADX INFO: renamed from: c */
        public static CharSequence m49811c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        /* JADX INFO: renamed from: d */
        public static boolean m49812d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    /* JADX INFO: renamed from: y2.p$e */
    public static class e {
        /* JADX INFO: renamed from: b */
        public static int m49814b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getChecked();
        }

        /* JADX INFO: renamed from: c */
        public static int m49815c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExpandedState();
        }

        /* JADX INFO: renamed from: d */
        public static CharSequence m49816d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getSupplementalDescription();
        }

        /* JADX INFO: renamed from: e */
        public static boolean m49817e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isFieldRequired();
        }
    }

    /* JADX INFO: renamed from: y2.p$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public final Object f47780a;

        public f(Object obj) {
            this.f47780a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static f m49818a(int i10, int i11, boolean z10) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        /* JADX INFO: renamed from: b */
        public static f m49819b(int i10, int i11, boolean z10, int i12) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    /* JADX INFO: renamed from: y2.p$g */
    public static class g {

        /* JADX INFO: renamed from: a */
        public final Object f47781a;

        public g(Object obj) {
            this.f47781a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static g m49820a(int i10, int i11, int i12, int i13, boolean z10) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10));
        }

        /* JADX INFO: renamed from: b */
        public static g m49821b(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    public C13038p(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f47729a = accessibilityNodeInfo;
    }

    /* JADX INFO: renamed from: O0 */
    public static C13038p m49708O0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C13038p(accessibilityNodeInfo);
    }

    /* JADX INFO: renamed from: Y */
    public static C13038p m49709Y() {
        return m49708O0(AccessibilityNodeInfo.obtain());
    }

    /* JADX INFO: renamed from: Z */
    public static C13038p m49710Z(View view) {
        return m49708O0(AccessibilityNodeInfo.obtain(view));
    }

    /* JADX INFO: renamed from: a0 */
    public static C13038p m49711a0(C13038p c13038p) {
        return m49708O0(AccessibilityNodeInfo.obtain(c13038p.f47729a));
    }

    /* JADX INFO: renamed from: g */
    public static String m49712g(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case Barcode.FORMAT_EAN_13 /* 32 */:
                return "ACTION_LONG_CLICK";
            case Barcode.FORMAT_EAN_8 /* 64 */:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case Barcode.FORMAT_ITF /* 128 */:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case Barcode.FORMAT_QR_CODE /* 256 */:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case Barcode.FORMAT_UPC_A /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case Barcode.FORMAT_UPC_E /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case Barcode.FORMAT_PDF417 /* 2048 */:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case Barcode.FORMAT_AZTEC /* 4096 */:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: q */
    public static ClickableSpan[] m49713q(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public static String m49714v(int i10) {
        if (i10 == 0) {
            return "UNDEFINED";
        }
        if (i10 == 1) {
            return "COLLAPSED";
        }
        if (i10 != 2) {
            return i10 != 3 ? "UNKNOWN" : "FULL";
        }
        return "PARTIAL";
    }

    /* JADX INFO: renamed from: A */
    public CharSequence m49715A() {
        return Build.VERSION.SDK_INT >= 36 ? e.m49816d(this.f47729a) : this.f47729a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY");
    }

    /* JADX INFO: renamed from: A0 */
    public void m49716A0(CharSequence charSequence) {
        this.f47729a.setPackageName(charSequence);
    }

    /* JADX INFO: renamed from: B */
    public CharSequence m49717B() {
        if (!m49725F()) {
            return this.f47729a.getText();
        }
        List<Integer> listM49760e = m49760e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List<Integer> listM49760e2 = m49760e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List<Integer> listM49760e3 = m49760e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List<Integer> listM49760e4 = m49760e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f47729a.getText(), 0, this.f47729a.getText().length()));
        for (int i10 = 0; i10 < listM49760e.size(); i10++) {
            spannableString.setSpan(new C13023a(listM49760e4.get(i10).intValue(), this, m49793w().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), listM49760e.get(i10).intValue(), listM49760e2.get(i10).intValue(), listM49760e3.get(i10).intValue());
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: B0 */
    public void m49718B0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f47729a.setPaneTitle(charSequence);
        } else {
            this.f47729a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: C */
    public CharSequence m49719C() {
        return Build.VERSION.SDK_INT >= 28 ? this.f47729a.getTooltipText() : this.f47729a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    /* JADX INFO: renamed from: C0 */
    public void m49720C0(View view) {
        this.f47730b = -1;
        this.f47729a.setParent(view);
    }

    /* JADX INFO: renamed from: D */
    public String m49721D() {
        return Build.VERSION.SDK_INT >= 33 ? c.m49807a(this.f47729a) : this.f47729a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    /* JADX INFO: renamed from: D0 */
    public void m49722D0(View view, int i10) {
        this.f47730b = i10;
        this.f47729a.setParent(view, i10);
    }

    /* JADX INFO: renamed from: E */
    public String m49723E() {
        return this.f47729a.getViewIdResourceName();
    }

    /* JADX INFO: renamed from: E0 */
    public void m49724E0(CharSequence charSequence) {
        this.f47729a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    /* JADX INFO: renamed from: F */
    public final boolean m49725F() {
        return !m49760e("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* JADX INFO: renamed from: F0 */
    public void m49726F0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f47729a.setScreenReaderFocusable(z10);
        } else {
            m49763f0(1, z10);
        }
    }

    /* JADX INFO: renamed from: G */
    public boolean m49727G() {
        return Build.VERSION.SDK_INT >= 34 ? d.m49812d(this.f47729a) : m49767i(64);
    }

    /* JADX INFO: renamed from: G0 */
    public void m49728G0(boolean z10) {
        this.f47729a.setScrollable(z10);
    }

    /* JADX INFO: renamed from: H */
    public boolean m49729H() {
        return this.f47729a.isCheckable();
    }

    /* JADX INFO: renamed from: H0 */
    public void m49730H0(boolean z10) {
        this.f47729a.setShowingHintText(z10);
    }

    @Deprecated
    /* JADX INFO: renamed from: I */
    public boolean m49731I() {
        return this.f47729a.isChecked();
    }

    /* JADX INFO: renamed from: I0 */
    public void m49732I0(View view, int i10) {
        this.f47731c = i10;
        this.f47729a.setSource(view, i10);
    }

    /* JADX INFO: renamed from: J */
    public boolean m49733J() {
        return this.f47729a.isClickable();
    }

    /* JADX INFO: renamed from: J0 */
    public void m49734J0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.m49806b(this.f47729a, charSequence);
        } else {
            this.f47729a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: K */
    public boolean m49735K() {
        return this.f47729a.isContextClickable();
    }

    /* JADX INFO: renamed from: K0 */
    public void m49736K0(CharSequence charSequence) {
        this.f47729a.setText(charSequence);
    }

    /* JADX INFO: renamed from: L */
    public boolean m49737L() {
        return this.f47729a.isEnabled();
    }

    /* JADX INFO: renamed from: L0 */
    public void m49738L0(View view) {
        this.f47729a.setTraversalAfter(view);
    }

    /* JADX INFO: renamed from: M */
    public boolean m49739M() {
        return Build.VERSION.SDK_INT >= 36 ? e.m49817e(this.f47729a) : this.f47729a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    /* JADX INFO: renamed from: M0 */
    public void m49740M0(boolean z10) {
        this.f47729a.setVisibleToUser(z10);
    }

    /* JADX INFO: renamed from: N */
    public boolean m49741N() {
        return this.f47729a.isFocusable();
    }

    /* JADX INFO: renamed from: N0 */
    public AccessibilityNodeInfo m49742N0() {
        return this.f47729a;
    }

    /* JADX INFO: renamed from: O */
    public boolean m49743O() {
        return this.f47729a.isFocused();
    }

    /* JADX INFO: renamed from: P */
    public boolean m49744P() {
        return m49767i(67108864);
    }

    /* JADX INFO: renamed from: Q */
    public boolean m49745Q() {
        return this.f47729a.isImportantForAccessibility();
    }

    /* JADX INFO: renamed from: R */
    public boolean m49746R() {
        return this.f47729a.isLongClickable();
    }

    /* JADX INFO: renamed from: S */
    public boolean m49747S() {
        return this.f47729a.isPassword();
    }

    /* JADX INFO: renamed from: T */
    public boolean m49748T() {
        return this.f47729a.isScrollable();
    }

    /* JADX INFO: renamed from: U */
    public boolean m49749U() {
        return this.f47729a.isSelected();
    }

    /* JADX INFO: renamed from: V */
    public boolean m49750V() {
        return this.f47729a.isShowingHintText();
    }

    /* JADX INFO: renamed from: W */
    public boolean m49751W() {
        return Build.VERSION.SDK_INT >= 33 ? c.m49808b(this.f47729a) : m49767i(8388608);
    }

    /* JADX INFO: renamed from: X */
    public boolean m49752X() {
        return this.f47729a.isVisibleToUser();
    }

    /* JADX INFO: renamed from: a */
    public void m49753a(int i10) {
        this.f47729a.addAction(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m49754b(a aVar) {
        this.f47729a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f47776a);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m49755b0(int i10, Bundle bundle) {
        return this.f47729a.performAction(i10, bundle);
    }

    /* JADX INFO: renamed from: c */
    public void m49756c(View view, int i10) {
        this.f47729a.addChild(view, i10);
    }

    @Deprecated
    /* JADX INFO: renamed from: c0 */
    public void m49757c0() {
    }

    /* JADX INFO: renamed from: d */
    public void m49758d(CharSequence charSequence, View view) {
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m49759d0(a aVar) {
        return this.f47729a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f47776a);
    }

    /* JADX INFO: renamed from: e */
    public final List<Integer> m49760e(String str) {
        ArrayList<Integer> integerArrayList = this.f47729a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f47729a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: e0 */
    public void m49761e0(boolean z10) {
        this.f47729a.setAccessibilityFocused(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C13038p)) {
            return false;
        }
        C13038p c13038p = (C13038p) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f47729a;
        if (accessibilityNodeInfo == null) {
            if (c13038p.f47729a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c13038p.f47729a)) {
            return false;
        }
        return this.f47731c == c13038p.f47731c && this.f47730b == c13038p.f47730b;
    }

    /* JADX INFO: renamed from: f */
    public List<a> m49762f() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f47729a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m49763f0(int i10, boolean z10) {
        Bundle bundleM49793w = m49793w();
        if (bundleM49793w != null) {
            int i11 = bundleM49793w.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            bundleM49793w.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i10 | i11);
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: g0 */
    public void m49764g0(Rect rect) {
        this.f47729a.setBoundsInParent(rect);
    }

    @Deprecated
    /* JADX INFO: renamed from: h */
    public int m49765h() {
        return this.f47729a.getActions();
    }

    /* JADX INFO: renamed from: h0 */
    public void m49766h0(Rect rect) {
        this.f47729a.setBoundsInScreen(rect);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f47729a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m49767i(int i10) {
        Bundle bundleM49793w = m49793w();
        return bundleM49793w != null && (bundleM49793w.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    /* JADX INFO: renamed from: i0 */
    public void m49768i0(boolean z10) {
        this.f47729a.setCanOpenPopup(z10);
    }

    @Deprecated
    /* JADX INFO: renamed from: j */
    public void m49769j(Rect rect) {
        this.f47729a.getBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: j0 */
    public void m49770j0(boolean z10) {
        this.f47729a.setCheckable(z10);
    }

    /* JADX INFO: renamed from: k */
    public void m49771k(Rect rect) {
        this.f47729a.getBoundsInScreen(rect);
    }

    @Deprecated
    /* JADX INFO: renamed from: k0 */
    public void m49772k0(boolean z10) {
        this.f47729a.setChecked(z10);
    }

    /* JADX INFO: renamed from: l */
    public void m49773l(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.m49810b(this.f47729a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f47729a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    /* JADX INFO: renamed from: l0 */
    public void m49774l0(CharSequence charSequence) {
        this.f47729a.setClassName(charSequence);
    }

    /* JADX INFO: renamed from: m */
    public int m49775m() {
        return Build.VERSION.SDK_INT >= 36 ? e.m49814b(this.f47729a) : this.f47729a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY", this.f47729a.isChecked() ? 1 : 0);
    }

    /* JADX INFO: renamed from: m0 */
    public void m49776m0(boolean z10) {
        this.f47729a.setClickable(z10);
    }

    /* JADX INFO: renamed from: n */
    public final String m49777n() {
        int iM49775m = m49775m();
        if (iM49775m == 1) {
            return "TRUE";
        }
        return iM49775m == 2 ? "PARTIAL" : "FALSE";
    }

    /* JADX INFO: renamed from: n0 */
    public void m49778n0(Object obj) {
        this.f47729a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((f) obj).f47780a);
    }

    /* JADX INFO: renamed from: o */
    public int m49779o() {
        return this.f47729a.getChildCount();
    }

    /* JADX INFO: renamed from: o0 */
    public void m49780o0(Object obj) {
        this.f47729a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((g) obj).f47781a);
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m49781p() {
        return this.f47729a.getClassName();
    }

    /* JADX INFO: renamed from: p0 */
    public void m49782p0(CharSequence charSequence) {
        this.f47729a.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: q0 */
    public void m49783q0(boolean z10) {
        this.f47729a.setDismissable(z10);
    }

    /* JADX INFO: renamed from: r */
    public CharSequence m49784r() {
        return Build.VERSION.SDK_INT >= 34 ? d.m49811c(this.f47729a) : this.f47729a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    /* JADX INFO: renamed from: r0 */
    public void m49785r0(boolean z10) {
        this.f47729a.setEnabled(z10);
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m49786s() {
        return this.f47729a.getContentDescription();
    }

    /* JADX INFO: renamed from: s0 */
    public void m49787s0(CharSequence charSequence) {
        this.f47729a.setError(charSequence);
    }

    /* JADX INFO: renamed from: t */
    public CharSequence m49788t() {
        return this.f47729a.getError();
    }

    /* JADX INFO: renamed from: t0 */
    public void m49789t0(boolean z10) {
        this.f47729a.setFocusable(z10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m49769j(rect);
        sb2.append("; boundsInParent: " + rect);
        m49771k(rect);
        sb2.append("; boundsInScreen: " + rect);
        m49773l(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(m49797y());
        sb2.append("; className: ");
        sb2.append(m49781p());
        sb2.append("; text: ");
        sb2.append(m49717B());
        sb2.append("; error: ");
        sb2.append(m49788t());
        sb2.append("; maxTextLength: ");
        sb2.append(m49795x());
        sb2.append("; stateDescription: ");
        sb2.append(m49799z());
        sb2.append("; contentDescription: ");
        sb2.append(m49786s());
        sb2.append("; supplementalDescription: ");
        sb2.append(m49715A());
        sb2.append("; tooltipText: ");
        sb2.append(m49719C());
        sb2.append("; viewIdResName: ");
        sb2.append(m49723E());
        sb2.append("; uniqueId: ");
        sb2.append(m49721D());
        sb2.append("; checkable: ");
        sb2.append(m49729H());
        sb2.append("; checked: ");
        sb2.append(m49777n());
        sb2.append("; fieldRequired: ");
        sb2.append(m49739M());
        sb2.append("; focusable: ");
        sb2.append(m49741N());
        sb2.append("; focused: ");
        sb2.append(m49743O());
        sb2.append("; selected: ");
        sb2.append(m49749U());
        sb2.append("; clickable: ");
        sb2.append(m49733J());
        sb2.append("; longClickable: ");
        sb2.append(m49746R());
        sb2.append("; contextClickable: ");
        sb2.append(m49735K());
        sb2.append("; expandedState: ");
        sb2.append(m49714v(m49790u()));
        sb2.append("; enabled: ");
        sb2.append(m49737L());
        sb2.append("; password: ");
        sb2.append(m49747S());
        sb2.append("; scrollable: " + m49748T());
        sb2.append("; containerTitle: ");
        sb2.append(m49784r());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(m49744P());
        sb2.append("; importantForAccessibility: ");
        sb2.append(m49745Q());
        sb2.append("; visible: ");
        sb2.append(m49752X());
        sb2.append("; isTextSelectable: ");
        sb2.append(m49751W());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(m49727G());
        sb2.append("; [");
        List<a> listM49762f = m49762f();
        for (int i10 = 0; i10 < listM49762f.size(); i10++) {
            a aVar = listM49762f.get(i10);
            String strM49712g = m49712g(aVar.m49802b());
            if (strM49712g.equals("ACTION_UNKNOWN") && aVar.m49803c() != null) {
                strM49712g = aVar.m49803c().toString();
            }
            sb2.append(strM49712g);
            if (i10 != listM49762f.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public int m49790u() {
        return Build.VERSION.SDK_INT >= 36 ? e.m49815c(this.f47729a) : this.f47729a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY", 0);
    }

    /* JADX INFO: renamed from: u0 */
    public void m49791u0(boolean z10) {
        this.f47729a.setFocused(z10);
    }

    /* JADX INFO: renamed from: v0 */
    public void m49792v0(boolean z10) {
        m49763f0(67108864, z10);
    }

    /* JADX INFO: renamed from: w */
    public Bundle m49793w() {
        return this.f47729a.getExtras();
    }

    /* JADX INFO: renamed from: w0 */
    public void m49794w0(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f47729a.setHeading(z10);
        } else {
            m49763f0(2, z10);
        }
    }

    /* JADX INFO: renamed from: x */
    public int m49795x() {
        return this.f47729a.getMaxTextLength();
    }

    /* JADX INFO: renamed from: x0 */
    public void m49796x0(CharSequence charSequence) {
        this.f47729a.setHintText(charSequence);
    }

    /* JADX INFO: renamed from: y */
    public CharSequence m49797y() {
        return this.f47729a.getPackageName();
    }

    /* JADX INFO: renamed from: y0 */
    public void m49798y0(View view) {
        this.f47729a.setLabelFor(view);
    }

    /* JADX INFO: renamed from: z */
    public CharSequence m49799z() {
        return Build.VERSION.SDK_INT >= 30 ? b.m49805a(this.f47729a) : this.f47729a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    /* JADX INFO: renamed from: z0 */
    public void m49800z0(int i10) {
        this.f47729a.setMaxTextLength(i10);
    }
}
