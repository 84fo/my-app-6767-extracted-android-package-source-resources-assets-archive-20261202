package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import p183i.C6366a;
import p183i.C6369d;
import p183i.C6371f;
import p183i.C6372g;
import p183i.C6373h;
import p183i.C6375j;
import p319o.InterfaceC9064c;
import p356p3.AbstractC9888a;
import p371q.C10154b1;
import p371q.C10158d;
import p371q.C10166f1;
import p371q.C10172h1;
import p371q.ViewOnClickListenerC10201v0;
import p407r3.AbstractC10584a;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends C0288b implements InterfaceC9064c {

    /* JADX INFO: renamed from: o0 */
    public static final C0271o f1151o0;

    /* JADX INFO: renamed from: A */
    public Rect f1152A;

    /* JADX INFO: renamed from: B */
    public int[] f1153B;

    /* JADX INFO: renamed from: C */
    public int[] f1154C;

    /* JADX INFO: renamed from: D */
    public final ImageView f1155D;

    /* JADX INFO: renamed from: E */
    public final Drawable f1156E;

    /* JADX INFO: renamed from: F */
    public final int f1157F;

    /* JADX INFO: renamed from: G */
    public final int f1158G;

    /* JADX INFO: renamed from: H */
    public final Intent f1159H;

    /* JADX INFO: renamed from: I */
    public final Intent f1160I;

    /* JADX INFO: renamed from: J */
    public final CharSequence f1161J;

    /* JADX INFO: renamed from: K */
    public InterfaceC0269m f1162K;

    /* JADX INFO: renamed from: L */
    public View.OnFocusChangeListener f1163L;

    /* JADX INFO: renamed from: M */
    public View.OnClickListener f1164M;

    /* JADX INFO: renamed from: N */
    public boolean f1165N;

    /* JADX INFO: renamed from: O */
    public boolean f1166O;

    /* JADX INFO: renamed from: P */
    public AbstractC9888a f1167P;

    /* JADX INFO: renamed from: Q */
    public boolean f1168Q;

    /* JADX INFO: renamed from: R */
    public CharSequence f1169R;

    /* JADX INFO: renamed from: S */
    public boolean f1170S;

    /* JADX INFO: renamed from: T */
    public boolean f1171T;

    /* JADX INFO: renamed from: U */
    public int f1172U;

    /* JADX INFO: renamed from: V */
    public boolean f1173V;

    /* JADX INFO: renamed from: W */
    public CharSequence f1174W;

    /* JADX INFO: renamed from: a0 */
    public CharSequence f1175a0;

    /* JADX INFO: renamed from: b0 */
    public boolean f1176b0;

    /* JADX INFO: renamed from: c0 */
    public int f1177c0;

    /* JADX INFO: renamed from: d0 */
    public SearchableInfo f1178d0;

    /* JADX INFO: renamed from: e0 */
    public Bundle f1179e0;

    /* JADX INFO: renamed from: f0 */
    public final Runnable f1180f0;

    /* JADX INFO: renamed from: g0 */
    public Runnable f1181g0;

    /* JADX INFO: renamed from: h0 */
    public final WeakHashMap<String, Drawable.ConstantState> f1182h0;

    /* JADX INFO: renamed from: i0 */
    public final View.OnClickListener f1183i0;

    /* JADX INFO: renamed from: j0 */
    public View.OnKeyListener f1184j0;

    /* JADX INFO: renamed from: k0 */
    public final TextView.OnEditorActionListener f1185k0;

    /* JADX INFO: renamed from: l0 */
    public final AdapterView.OnItemClickListener f1186l0;

    /* JADX INFO: renamed from: m0 */
    public final AdapterView.OnItemSelectedListener f1187m0;

    /* JADX INFO: renamed from: n0 */
    public TextWatcher f1188n0;

    /* JADX INFO: renamed from: p */
    public final SearchAutoComplete f1189p;

    /* JADX INFO: renamed from: q */
    public final View f1190q;

    /* JADX INFO: renamed from: r */
    public final View f1191r;

    /* JADX INFO: renamed from: s */
    public final View f1192s;

    /* JADX INFO: renamed from: t */
    public final ImageView f1193t;

    /* JADX INFO: renamed from: u */
    public final ImageView f1194u;

    /* JADX INFO: renamed from: v */
    public final ImageView f1195v;

    /* JADX INFO: renamed from: w */
    public final ImageView f1196w;

    /* JADX INFO: renamed from: x */
    public final View f1197x;

    /* JADX INFO: renamed from: y */
    public C0273q f1198y;

    /* JADX INFO: renamed from: z */
    public Rect f1199z;

    public static class SearchAutoComplete extends C10158d {

        /* JADX INFO: renamed from: e */
        public int f1200e;

        /* JADX INFO: renamed from: f */
        public SearchView f1201f;

        /* JADX INFO: renamed from: g */
        public boolean f1202g;

        /* JADX INFO: renamed from: h */
        public final Runnable f1203h;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$a */
        public class RunnableC0256a implements Runnable {
            public RunnableC0256a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete.this.m1099d();
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, C6366a.f24277q);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return Barcode.FORMAT_QR_CODE;
            }
            if (i10 < 600) {
                return (i10 < 640 || i11 < 480) ? 160 : 192;
            }
            return 192;
        }

        /* JADX INFO: renamed from: b */
        public void m1097b() {
            if (Build.VERSION.SDK_INT < 29) {
                SearchView.f1151o0.m1107c(this);
                return;
            }
            C0267k.m1101b(this, 1);
            if (enoughToFilter()) {
                showDropDown();
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m1098c() {
            return TextUtils.getTrimmedLength(getText()) == 0;
        }

        /* JADX INFO: renamed from: d */
        public void m1099d() {
            if (this.f1202g) {
                ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this, 0);
                this.f1202g = false;
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f1200e <= 0 || super.enoughToFilter();
        }

        @Override // p371q.C10158d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f1202g) {
                removeCallbacks(this.f1203h);
                post(this.f1203h);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            this.f1201f.m1083X();
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f1201f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f1201f.hasFocus() && getVisibility() == 0) {
                this.f1202g = true;
                if (SearchView.m1060K(getContext())) {
                    m1097b();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z10) {
                this.f1202g = false;
                removeCallbacks(this.f1203h);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f1202g = true;
                    return;
                }
                this.f1202g = false;
                removeCallbacks(this.f1203h);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f1201f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f1200e = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f1203h = new RunnableC0256a();
            this.f1200e = getThreshold();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$a */
    public class C0257a implements TextWatcher {
        public C0257a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView.this.m1082W(charSequence);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$b */
    public class RunnableC0258b implements Runnable {
        public RunnableC0258b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.m1089d0();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$c */
    public class RunnableC0259c implements Runnable {
        public RunnableC0259c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC9888a abstractC9888a = SearchView.this.f1167P;
            if (abstractC9888a instanceof ViewOnClickListenerC10201v0) {
                abstractC9888a.mo39460a(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$d */
    public class ViewOnFocusChangeListenerC0260d implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC0260d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f1163L;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$e */
    public class ViewOnLayoutChangeListenerC0261e implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC0261e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView.this.m1096z();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$f */
    public class ViewOnClickListenerC0262f implements View.OnClickListener {
        public ViewOnClickListenerC0262f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f1193t) {
                searchView.m1079T();
                return;
            }
            if (view == searchView.f1195v) {
                searchView.m1075P();
                return;
            }
            if (view == searchView.f1194u) {
                searchView.m1080U();
            } else if (view == searchView.f1196w) {
                searchView.m1084Y();
            } else if (view == searchView.f1189p) {
                searchView.m1066F();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$g */
    public class ViewOnKeyListenerC0263g implements View.OnKeyListener {
        public ViewOnKeyListenerC0263g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f1178d0 == null) {
                return false;
            }
            if (searchView.f1189p.isPopupShowing() && SearchView.this.f1189p.getListSelection() != -1) {
                return SearchView.this.m1081V(view, i10, keyEvent);
            }
            if (SearchView.this.f1189p.m1098c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i10 != 66) {
                return false;
            }
            view.cancelLongPress();
            SearchView searchView2 = SearchView.this;
            searchView2.m1073N(0, null, searchView2.f1189p.getText().toString());
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$h */
    public class C0264h implements TextView.OnEditorActionListener {
        public C0264h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.m1080U();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$i */
    public class C0265i implements AdapterView.OnItemClickListener {
        public C0265i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.m1076Q(i10, 0, null);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$j */
    public class C0266j implements AdapterView.OnItemSelectedListener {
        public C0266j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.m1077R(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$k */
    public static class C0267k {
        /* JADX INFO: renamed from: a */
        public static void m1100a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        /* JADX INFO: renamed from: b */
        public static void m1101b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$l */
    public interface InterfaceC0268l {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$m */
    public interface InterfaceC0269m {
        /* JADX INFO: renamed from: a */
        boolean mo1102a(String str);

        /* JADX INFO: renamed from: b */
        boolean mo1103b(String str);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$n */
    public interface InterfaceC0270n {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$o */
    public static class C0271o {

        /* JADX INFO: renamed from: a */
        public Method f1215a;

        /* JADX INFO: renamed from: b */
        public Method f1216b;

        /* JADX INFO: renamed from: c */
        public Method f1217c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public C0271o() {
            this.f1215a = null;
            this.f1216b = null;
            this.f1217c = null;
            m1104d();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
                this.f1215a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
                this.f1216b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.f1217c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        /* JADX INFO: renamed from: d */
        public static void m1104d() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }

        /* JADX INFO: renamed from: a */
        public void m1105a(AutoCompleteTextView autoCompleteTextView) {
            m1104d();
            Method method = this.f1216b;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m1106b(AutoCompleteTextView autoCompleteTextView) {
            m1104d();
            Method method = this.f1215a;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, null);
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m1107c(AutoCompleteTextView autoCompleteTextView) {
            m1104d();
            Method method = this.f1217c;
            if (method != null) {
                try {
                    method.invoke(autoCompleteTextView, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$p */
    public static class C0272p extends AbstractC10584a {
        public static final Parcelable.Creator<C0272p> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public boolean f1218c;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$p$a */
        public class a implements Parcelable.ClassLoaderCreator<C0272p> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0272p createFromParcel(Parcel parcel) {
                return new C0272p(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0272p createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0272p(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C0272p[] newArray(int i10) {
                return new C0272p[i10];
            }
        }

        public C0272p(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f1218c + "}";
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f1218c));
        }

        public C0272p(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1218c = ((Boolean) parcel.readValue(null)).booleanValue();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$q */
    public static class C0273q extends TouchDelegate {

        /* JADX INFO: renamed from: a */
        public final View f1219a;

        /* JADX INFO: renamed from: b */
        public final Rect f1220b;

        /* JADX INFO: renamed from: c */
        public final Rect f1221c;

        /* JADX INFO: renamed from: d */
        public final Rect f1222d;

        /* JADX INFO: renamed from: e */
        public final int f1223e;

        /* JADX INFO: renamed from: f */
        public boolean f1224f;

        public C0273q(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f1223e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f1220b = new Rect();
            this.f1222d = new Rect();
            this.f1221c = new Rect();
            m1111a(rect, rect2);
            this.f1219a = view;
        }

        /* JADX INFO: renamed from: a */
        public void m1111a(Rect rect, Rect rect2) {
            this.f1220b.set(rect);
            this.f1222d.set(rect);
            Rect rect3 = this.f1222d;
            int i10 = this.f1223e;
            rect3.inset(-i10, -i10);
            this.f1221c.set(rect2);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x5 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f1224f;
                    if (z11 && !this.f1222d.contains(x5, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f1224f;
                    this.f1224f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f1220b.contains(x5, y10)) {
                this.f1224f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            if (!z10 || this.f1221c.contains(x5, y10)) {
                Rect rect = this.f1221c;
                motionEvent.setLocation(x5 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(this.f1219a.getWidth() / 2, this.f1219a.getHeight() / 2);
            }
            return this.f1219a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f1151o0 = Build.VERSION.SDK_INT < 29 ? new C0271o() : null;
    }

    public SearchView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m1060K(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(C6369d.f24302g);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(C6369d.f24303h);
    }

    private void setQuery(CharSequence charSequence) {
        this.f1189p.setText(charSequence);
        this.f1189p.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    /* JADX INFO: renamed from: A */
    public final Intent m1061A(String str, Uri uri, String str2, String str3, int i10, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f1175a0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f1179e0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i10 != 0) {
            intent.putExtra("action_key", i10);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f1178d0.getSearchActivity());
        return intent;
    }

    /* JADX INFO: renamed from: B */
    public final Intent m1062B(Cursor cursor, int i10, String str) {
        int position;
        String strM40855n;
        try {
            String strM40855n2 = ViewOnClickListenerC10201v0.m40855n(cursor, "suggest_intent_action");
            if (strM40855n2 == null) {
                strM40855n2 = this.f1178d0.getSuggestIntentAction();
            }
            if (strM40855n2 == null) {
                strM40855n2 = "android.intent.action.SEARCH";
            }
            String str2 = strM40855n2;
            String strM40855n3 = ViewOnClickListenerC10201v0.m40855n(cursor, "suggest_intent_data");
            if (strM40855n3 == null) {
                strM40855n3 = this.f1178d0.getSuggestIntentData();
            }
            if (strM40855n3 != null && (strM40855n = ViewOnClickListenerC10201v0.m40855n(cursor, "suggest_intent_data_id")) != null) {
                strM40855n3 = strM40855n3 + "/" + Uri.encode(strM40855n);
            }
            return m1061A(str2, strM40855n3 == null ? null : Uri.parse(strM40855n3), ViewOnClickListenerC10201v0.m40855n(cursor, "suggest_intent_extra_data"), ViewOnClickListenerC10201v0.m40855n(cursor, "suggest_intent_query"), i10, str);
        } catch (RuntimeException e10) {
            try {
                position = cursor.getPosition();
            } catch (RuntimeException unused) {
                position = -1;
            }
            Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public final Intent m1063C(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f1179e0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    /* JADX INFO: renamed from: D */
    public final Intent m1064D(Intent intent, SearchableInfo searchableInfo) {
        Intent intent2 = new Intent(intent);
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        intent2.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
        return intent2;
    }

    /* JADX INFO: renamed from: E */
    public final void m1065E() {
        this.f1189p.dismissDropDown();
    }

    /* JADX INFO: renamed from: F */
    public void m1066F() {
        if (Build.VERSION.SDK_INT >= 29) {
            C0267k.m1100a(this.f1189p);
            return;
        }
        C0271o c0271o = f1151o0;
        c0271o.m1106b(this.f1189p);
        c0271o.m1105a(this.f1189p);
    }

    /* JADX INFO: renamed from: G */
    public final void m1067G(View view, Rect rect) {
        view.getLocationInWindow(this.f1153B);
        getLocationInWindow(this.f1154C);
        int[] iArr = this.f1153B;
        int i10 = iArr[1];
        int[] iArr2 = this.f1154C;
        int i11 = i10 - iArr2[1];
        int i12 = iArr[0] - iArr2[0];
        rect.set(i12, i11, view.getWidth() + i12, view.getHeight() + i11);
    }

    /* JADX INFO: renamed from: H */
    public final CharSequence m1068H(CharSequence charSequence) {
        if (!this.f1165N || this.f1156E == null) {
            return charSequence;
        }
        int textSize = (int) (((double) this.f1189p.getTextSize()) * 1.25d);
        this.f1156E.setBounds(0, 0, textSize, textSize);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
        spannableStringBuilder.setSpan(new ImageSpan(this.f1156E), 1, 2, 33);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m1069I() {
        Intent intent;
        SearchableInfo searchableInfo = this.f1178d0;
        if (searchableInfo != null && searchableInfo.getVoiceSearchEnabled()) {
            if (this.f1178d0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f1159H;
            } else {
                intent = this.f1178d0.getVoiceSearchLaunchRecognizer() ? this.f1160I : null;
            }
            if (intent != null && getContext().getPackageManager().resolveActivity(intent, 65536) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: J */
    public boolean m1070J() {
        return this.f1166O;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m1071L() {
        return (this.f1168Q || this.f1173V) && !m1070J();
    }

    /* JADX INFO: renamed from: M */
    public final void m1072M(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            getContext().startActivity(intent);
        } catch (RuntimeException e10) {
            Log.e("SearchView", "Failed launch activity: " + intent, e10);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m1073N(int i10, String str, String str2) {
        getContext().startActivity(m1061A("android.intent.action.SEARCH", null, null, str2, i10, str));
    }

    /* JADX INFO: renamed from: O */
    public final boolean m1074O(int i10, int i11, String str) {
        Cursor cursorMo39461c = this.f1167P.mo39461c();
        if (cursorMo39461c == null || !cursorMo39461c.moveToPosition(i10)) {
            return false;
        }
        m1072M(m1062B(cursorMo39461c, i11, str));
        return true;
    }

    /* JADX INFO: renamed from: P */
    public void m1075P() {
        if (!TextUtils.isEmpty(this.f1189p.getText())) {
            this.f1189p.setText(BuildConfig.FLAVOR);
            this.f1189p.requestFocus();
            this.f1189p.setImeVisibility(true);
        } else if (this.f1165N) {
            clearFocus();
            m1094i0(true);
        }
    }

    /* JADX INFO: renamed from: Q */
    public boolean m1076Q(int i10, int i11, String str) {
        m1074O(i10, 0, null);
        this.f1189p.setImeVisibility(false);
        m1065E();
        return true;
    }

    /* JADX INFO: renamed from: R */
    public boolean m1077R(int i10) {
        m1086a0(i10);
        return true;
    }

    /* JADX INFO: renamed from: S */
    public void m1078S(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* JADX INFO: renamed from: T */
    public void m1079T() {
        m1094i0(false);
        this.f1189p.requestFocus();
        this.f1189p.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f1164M;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m1080U() {
        Editable text = this.f1189p.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        InterfaceC0269m interfaceC0269m = this.f1162K;
        if (interfaceC0269m == null || !interfaceC0269m.mo1103b(text.toString())) {
            if (this.f1178d0 != null) {
                m1073N(0, null, text.toString());
            }
            this.f1189p.setImeVisibility(false);
            m1065E();
        }
    }

    /* JADX INFO: renamed from: V */
    public boolean m1081V(View view, int i10, KeyEvent keyEvent) {
        if (this.f1178d0 != null && this.f1167P != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
            if (i10 == 66 || i10 == 84 || i10 == 61) {
                return m1076Q(this.f1189p.getListSelection(), 0, null);
            }
            if (i10 == 21 || i10 == 22) {
                this.f1189p.setSelection(i10 == 21 ? 0 : this.f1189p.length());
                this.f1189p.setListSelection(0);
                this.f1189p.clearListSelection();
                this.f1189p.m1097b();
                return true;
            }
            if (i10 == 19) {
                this.f1189p.getListSelection();
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: W */
    public void m1082W(CharSequence charSequence) {
        Editable text = this.f1189p.getText();
        this.f1175a0 = text;
        boolean zIsEmpty = TextUtils.isEmpty(text);
        m1093h0(!zIsEmpty);
        m1095j0(zIsEmpty);
        m1088c0();
        m1092g0();
        if (this.f1162K != null && !TextUtils.equals(charSequence, this.f1174W)) {
            this.f1162K.mo1102a(charSequence.toString());
        }
        this.f1174W = charSequence.toString();
    }

    /* JADX INFO: renamed from: X */
    public void m1083X() {
        m1094i0(m1070J());
        m1085Z();
        if (this.f1189p.hasFocus()) {
            m1066F();
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m1084Y() {
        SearchableInfo searchableInfo = this.f1178d0;
        if (searchableInfo == null) {
            return;
        }
        try {
            if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                getContext().startActivity(m1064D(this.f1159H, searchableInfo));
            } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                getContext().startActivity(m1063C(this.f1160I, searchableInfo));
            }
        } catch (ActivityNotFoundException unused) {
            Log.w("SearchView", "Could not find voice search activity");
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m1085Z() {
        post(this.f1180f0);
    }

    /* JADX INFO: renamed from: a0 */
    public final void m1086a0(int i10) {
        Editable text = this.f1189p.getText();
        Cursor cursorMo39461c = this.f1167P.mo39461c();
        if (cursorMo39461c == null) {
            return;
        }
        if (!cursorMo39461c.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        CharSequence charSequenceConvertToString = this.f1167P.convertToString(cursorMo39461c);
        if (charSequenceConvertToString != null) {
            setQuery(charSequenceConvertToString);
        } else {
            setQuery(text);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m1087b0(CharSequence charSequence, boolean z10) {
        this.f1189p.setText(charSequence);
        if (charSequence != null) {
            SearchAutoComplete searchAutoComplete = this.f1189p;
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f1175a0 = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m1080U();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m1088c0() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f1189p.getText());
        this.f1195v.setVisibility(!zIsEmpty || (this.f1165N && !this.f1176b0) ? 0 : 8);
        Drawable drawable = this.f1195v.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f1171T = true;
        super.clearFocus();
        this.f1189p.clearFocus();
        this.f1189p.setImeVisibility(false);
        this.f1171T = false;
    }

    /* JADX INFO: renamed from: d0 */
    public void m1089d0() {
        int[] iArr = this.f1189p.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f1191r.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f1192s.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m1090e0() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f1189p;
        if (queryHint == null) {
            queryHint = BuildConfig.FLAVOR;
        }
        searchAutoComplete.setHint(m1068H(queryHint));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m1091f0() {
        this.f1189p.setThreshold(this.f1178d0.getSuggestThreshold());
        this.f1189p.setImeOptions(this.f1178d0.getImeOptions());
        int inputType = this.f1178d0.getInputType();
        if ((inputType & 15) == 1) {
            inputType &= -65537;
            if (this.f1178d0.getSuggestAuthority() != null) {
                inputType |= 589824;
            }
        }
        this.f1189p.setInputType(inputType);
        AbstractC9888a abstractC9888a = this.f1167P;
        if (abstractC9888a != null) {
            abstractC9888a.mo39460a(null);
        }
        if (this.f1178d0.getSuggestAuthority() != null) {
            ViewOnClickListenerC10201v0 viewOnClickListenerC10201v0 = new ViewOnClickListenerC10201v0(getContext(), this, this.f1178d0, this.f1182h0);
            this.f1167P = viewOnClickListenerC10201v0;
            this.f1189p.setAdapter(viewOnClickListenerC10201v0);
            ((ViewOnClickListenerC10201v0) this.f1167P).m40869w(this.f1170S ? 2 : 1);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m1092g0() {
        this.f1192s.setVisibility((m1071L() && (this.f1194u.getVisibility() == 0 || this.f1196w.getVisibility() == 0)) ? 0 : 8);
    }

    public int getImeOptions() {
        return this.f1189p.getImeOptions();
    }

    public int getInputType() {
        return this.f1189p.getInputType();
    }

    public int getMaxWidth() {
        return this.f1172U;
    }

    public CharSequence getQuery() {
        return this.f1189p.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f1169R;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f1178d0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f1161J : getContext().getText(this.f1178d0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f1158G;
    }

    public int getSuggestionRowLayout() {
        return this.f1157F;
    }

    public AbstractC9888a getSuggestionsAdapter() {
        return this.f1167P;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m1093h0(boolean z10) {
        this.f1194u.setVisibility((this.f1168Q && m1071L() && hasFocus() && (z10 || !this.f1173V)) ? 0 : 8);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m1094i0(boolean z10) {
        this.f1166O = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f1189p.getText());
        this.f1193t.setVisibility(i11);
        m1093h0(!zIsEmpty);
        this.f1190q.setVisibility(z10 ? 8 : 0);
        if (this.f1155D.getDrawable() != null && !this.f1165N) {
            i10 = 0;
        }
        this.f1155D.setVisibility(i10);
        m1088c0();
        m1095j0(zIsEmpty);
        m1092g0();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m1095j0(boolean z10) {
        int i10 = 8;
        if (this.f1173V && !m1070J() && z10) {
            this.f1194u.setVisibility(8);
            i10 = 0;
        }
        this.f1196w.setVisibility(i10);
    }

    @Override // p319o.InterfaceC9064c
    public void onActionViewCollapsed() {
        m1087b0(BuildConfig.FLAVOR, false);
        clearFocus();
        m1094i0(true);
        this.f1189p.setImeOptions(this.f1177c0);
        this.f1176b0 = false;
    }

    @Override // p319o.InterfaceC9064c
    public void onActionViewExpanded() {
        if (this.f1176b0) {
            return;
        }
        this.f1176b0 = true;
        int imeOptions = this.f1189p.getImeOptions();
        this.f1177c0 = imeOptions;
        this.f1189p.setImeOptions(imeOptions | 33554432);
        this.f1189p.setText(BuildConfig.FLAVOR);
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f1180f0);
        post(this.f1181g0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.C0288b, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            m1067G(this.f1189p, this.f1199z);
            Rect rect = this.f1152A;
            Rect rect2 = this.f1199z;
            rect.set(rect2.left, 0, rect2.right, i13 - i11);
            C0273q c0273q = this.f1198y;
            if (c0273q != null) {
                c0273q.m1111a(this.f1152A, this.f1199z);
                return;
            }
            C0273q c0273q2 = new C0273q(this.f1152A, this.f1199z, this.f1189p);
            this.f1198y = c0273q2;
            setTouchDelegate(c0273q2);
        }
    }

    @Override // androidx.appcompat.widget.C0288b, android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        if (m1070J()) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f1172U;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f1172U;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f1172U) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0272p)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0272p c0272p = (C0272p) parcelable;
        super.onRestoreInstanceState(c0272p.m41866a());
        m1094i0(c0272p.f1218c);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0272p c0272p = new C0272p(super.onSaveInstanceState());
        c0272p.f1218c = m1070J();
        return c0272p;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        m1085Z();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (this.f1171T || !isFocusable()) {
            return false;
        }
        if (m1070J()) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f1189p.requestFocus(i10, rect);
        if (zRequestFocus) {
            m1094i0(false);
        }
        return zRequestFocus;
    }

    public void setAppSearchData(Bundle bundle) {
        this.f1179e0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            m1075P();
        } else {
            m1079T();
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f1165N == z10) {
            return;
        }
        this.f1165N = z10;
        m1094i0(z10);
        m1090e0();
    }

    public void setImeOptions(int i10) {
        this.f1189p.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f1189p.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f1172U = i10;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC0268l interfaceC0268l) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f1163L = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC0269m interfaceC0269m) {
        this.f1162K = interfaceC0269m;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f1164M = onClickListener;
    }

    public void setOnSuggestionListener(InterfaceC0270n interfaceC0270n) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f1169R = charSequence;
        m1090e0();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f1170S = z10;
        AbstractC9888a abstractC9888a = this.f1167P;
        if (abstractC9888a instanceof ViewOnClickListenerC10201v0) {
            ((ViewOnClickListenerC10201v0) abstractC9888a).m40869w(z10 ? 2 : 1);
        }
    }

    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f1178d0 = searchableInfo;
        if (searchableInfo != null) {
            m1091f0();
            m1090e0();
        }
        boolean zM1069I = m1069I();
        this.f1173V = zM1069I;
        if (zM1069I) {
            this.f1189p.setPrivateImeOptions("nm");
        }
        m1094i0(m1070J());
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f1168Q = z10;
        m1094i0(m1070J());
    }

    public void setSuggestionsAdapter(AbstractC9888a abstractC9888a) {
        this.f1167P = abstractC9888a;
        this.f1189p.setAdapter(abstractC9888a);
    }

    /* JADX INFO: renamed from: z */
    public void m1096z() {
        if (this.f1197x.getWidth() > 1) {
            Resources resources = getContext().getResources();
            int paddingLeft = this.f1191r.getPaddingLeft();
            Rect rect = new Rect();
            boolean zM40656b = C10172h1.m40656b(this);
            int dimensionPixelSize = this.f1165N ? resources.getDimensionPixelSize(C6369d.f24300e) + resources.getDimensionPixelSize(C6369d.f24301f) : 0;
            this.f1189p.getDropDownBackground().getPadding(rect);
            this.f1189p.setDropDownHorizontalOffset(zM40656b ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
            this.f1189p.setDropDownWidth((((this.f1197x.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
        }
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24254K);
    }

    public SearchView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1199z = new Rect();
        this.f1152A = new Rect();
        this.f1153B = new int[2];
        this.f1154C = new int[2];
        this.f1180f0 = new RunnableC0258b();
        this.f1181g0 = new RunnableC0259c();
        this.f1182h0 = new WeakHashMap<>();
        ViewOnClickListenerC0262f viewOnClickListenerC0262f = new ViewOnClickListenerC0262f();
        this.f1183i0 = viewOnClickListenerC0262f;
        this.f1184j0 = new ViewOnKeyListenerC0263g();
        C0264h c0264h = new C0264h();
        this.f1185k0 = c0264h;
        C0265i c0265i = new C0265i();
        this.f1186l0 = c0265i;
        C0266j c0266j = new C0266j();
        this.f1187m0 = c0266j;
        this.f1188n0 = new C0257a();
        C10154b1 c10154b1M40545v = C10154b1.m40545v(context, attributeSet, C6375j.f24603h2, i10, 0);
        C0400o0.m2279k0(this, context, C6375j.f24603h2, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        LayoutInflater.from(context).inflate(c10154b1M40545v.m40559n(C6375j.f24653r2, C6372g.f24418t), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(C6371f.f24360I);
        this.f1189p = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f1190q = findViewById(C6371f.f24356E);
        View viewFindViewById = findViewById(C6371f.f24359H);
        this.f1191r = viewFindViewById;
        View viewFindViewById2 = findViewById(C6371f.f24366O);
        this.f1192s = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(C6371f.f24354C);
        this.f1193t = imageView;
        ImageView imageView2 = (ImageView) findViewById(C6371f.f24357F);
        this.f1194u = imageView2;
        ImageView imageView3 = (ImageView) findViewById(C6371f.f24355D);
        this.f1195v = imageView3;
        ImageView imageView4 = (ImageView) findViewById(C6371f.f24361J);
        this.f1196w = imageView4;
        ImageView imageView5 = (ImageView) findViewById(C6371f.f24358G);
        this.f1155D = imageView5;
        C0400o0.m2291q0(viewFindViewById, c10154b1M40545v.m40552g(C6375j.f24658s2));
        C0400o0.m2291q0(viewFindViewById2, c10154b1M40545v.m40552g(C6375j.f24678w2));
        imageView.setImageDrawable(c10154b1M40545v.m40552g(C6375j.f24673v2));
        imageView2.setImageDrawable(c10154b1M40545v.m40552g(C6375j.f24643p2));
        imageView3.setImageDrawable(c10154b1M40545v.m40552g(C6375j.f24628m2));
        imageView4.setImageDrawable(c10154b1M40545v.m40552g(C6375j.f24688y2));
        imageView5.setImageDrawable(c10154b1M40545v.m40552g(C6375j.f24673v2));
        this.f1156E = c10154b1M40545v.m40552g(C6375j.f24668u2);
        C10166f1.m40650a(imageView, getResources().getString(C6373h.f24435p));
        this.f1157F = c10154b1M40545v.m40559n(C6375j.f24683x2, C6372g.f24417s);
        this.f1158G = c10154b1M40545v.m40559n(C6375j.f24633n2, 0);
        imageView.setOnClickListener(viewOnClickListenerC0262f);
        imageView3.setOnClickListener(viewOnClickListenerC0262f);
        imageView2.setOnClickListener(viewOnClickListenerC0262f);
        imageView4.setOnClickListener(viewOnClickListenerC0262f);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC0262f);
        searchAutoComplete.addTextChangedListener(this.f1188n0);
        searchAutoComplete.setOnEditorActionListener(c0264h);
        searchAutoComplete.setOnItemClickListener(c0265i);
        searchAutoComplete.setOnItemSelectedListener(c0266j);
        searchAutoComplete.setOnKeyListener(this.f1184j0);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC0260d());
        setIconifiedByDefault(c10154b1M40545v.m40546a(C6375j.f24648q2, true));
        int iM40551f = c10154b1M40545v.m40551f(C6375j.f24613j2, -1);
        if (iM40551f != -1) {
            setMaxWidth(iM40551f);
        }
        this.f1161J = c10154b1M40545v.m40561p(C6375j.f24638o2);
        this.f1169R = c10154b1M40545v.m40561p(C6375j.f24663t2);
        int iM40556k = c10154b1M40545v.m40556k(C6375j.f24623l2, -1);
        if (iM40556k != -1) {
            setImeOptions(iM40556k);
        }
        int iM40556k2 = c10154b1M40545v.m40556k(C6375j.f24618k2, -1);
        if (iM40556k2 != -1) {
            setInputType(iM40556k2);
        }
        setFocusable(c10154b1M40545v.m40546a(C6375j.f24608i2, true));
        c10154b1M40545v.m40566x();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f1159H = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f1160I = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f1197x = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0261e());
        }
        m1094i0(this.f1165N);
        m1090e0();
    }
}
