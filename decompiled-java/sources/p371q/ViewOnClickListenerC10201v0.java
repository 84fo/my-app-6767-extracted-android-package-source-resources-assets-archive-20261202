package p371q;

import android.R;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;
import p183i.C6366a;
import p183i.C6371f;
import p261l2.C7418b;
import p356p3.AbstractC9890c;

/* JADX INFO: renamed from: q.v0 */
/* JADX INFO: loaded from: classes.dex */
public class ViewOnClickListenerC10201v0 extends AbstractC9890c implements View.OnClickListener {

    /* JADX INFO: renamed from: l */
    public final SearchView f38404l;

    /* JADX INFO: renamed from: m */
    public final SearchableInfo f38405m;

    /* JADX INFO: renamed from: n */
    public final Context f38406n;

    /* JADX INFO: renamed from: o */
    public final WeakHashMap<String, Drawable.ConstantState> f38407o;

    /* JADX INFO: renamed from: p */
    public final int f38408p;

    /* JADX INFO: renamed from: q */
    public boolean f38409q;

    /* JADX INFO: renamed from: r */
    public int f38410r;

    /* JADX INFO: renamed from: s */
    public ColorStateList f38411s;

    /* JADX INFO: renamed from: t */
    public int f38412t;

    /* JADX INFO: renamed from: u */
    public int f38413u;

    /* JADX INFO: renamed from: v */
    public int f38414v;

    /* JADX INFO: renamed from: w */
    public int f38415w;

    /* JADX INFO: renamed from: x */
    public int f38416x;

    /* JADX INFO: renamed from: y */
    public int f38417y;

    /* JADX INFO: renamed from: q.v0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final TextView f38418a;

        /* JADX INFO: renamed from: b */
        public final TextView f38419b;

        /* JADX INFO: renamed from: c */
        public final ImageView f38420c;

        /* JADX INFO: renamed from: d */
        public final ImageView f38421d;

        /* JADX INFO: renamed from: e */
        public final ImageView f38422e;

        public a(View view) {
            this.f38418a = (TextView) view.findViewById(R.id.text1);
            this.f38419b = (TextView) view.findViewById(R.id.text2);
            this.f38420c = (ImageView) view.findViewById(R.id.icon1);
            this.f38421d = (ImageView) view.findViewById(R.id.icon2);
            this.f38422e = (ImageView) view.findViewById(C6371f.f24391s);
        }
    }

    public ViewOnClickListenerC10201v0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), null, true);
        this.f38409q = false;
        this.f38410r = 1;
        this.f38412t = -1;
        this.f38413u = -1;
        this.f38414v = -1;
        this.f38415w = -1;
        this.f38416x = -1;
        this.f38417y = -1;
        this.f38404l = searchView;
        this.f38405m = searchableInfo;
        this.f38408p = searchView.getSuggestionCommitIconResId();
        this.f38406n = context;
        this.f38407o = weakHashMap;
    }

    /* JADX INFO: renamed from: n */
    public static String m40855n(Cursor cursor, String str) {
        return m40856v(cursor, cursor.getColumnIndex(str));
    }

    /* JADX INFO: renamed from: v */
    public static String m40856v(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m40857A(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // p356p3.AbstractC9888a, p356p3.C9889b.a
    /* JADX INFO: renamed from: a */
    public void mo39460a(Cursor cursor) {
        if (this.f38409q) {
            Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.mo39460a(cursor);
            if (cursor != null) {
                this.f38412t = cursor.getColumnIndex("suggest_text_1");
                this.f38413u = cursor.getColumnIndex("suggest_text_2");
                this.f38414v = cursor.getColumnIndex("suggest_text_2_url");
                this.f38415w = cursor.getColumnIndex("suggest_icon_1");
                this.f38416x = cursor.getColumnIndex("suggest_icon_2");
                this.f38417y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e10);
        }
    }

    @Override // p356p3.C9889b.a
    /* JADX INFO: renamed from: b */
    public Cursor mo39468b(CharSequence charSequence) {
        String string = charSequence == null ? BuildConfig.FLAVOR : charSequence.toString();
        if (this.f38404l.getVisibility() == 0 && this.f38404l.getWindowVisibility() == 0) {
            try {
                Cursor cursorM40868u = m40868u(this.f38405m, string, 50);
                if (cursorM40868u != null) {
                    cursorM40868u.getCount();
                    return cursorM40868u;
                }
            } catch (RuntimeException e10) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e10);
            }
        }
        return null;
    }

    @Override // p356p3.AbstractC9888a, p356p3.C9889b.a
    public CharSequence convertToString(Cursor cursor) {
        String strM40855n;
        String strM40855n2;
        if (cursor == null) {
            return null;
        }
        String strM40855n3 = m40855n(cursor, "suggest_intent_query");
        if (strM40855n3 != null) {
            return strM40855n3;
        }
        if (this.f38405m.shouldRewriteQueryFromData() && (strM40855n2 = m40855n(cursor, "suggest_intent_data")) != null) {
            return strM40855n2;
        }
        if (!this.f38405m.shouldRewriteQueryFromText() || (strM40855n = m40855n(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strM40855n;
    }

    @Override // p356p3.AbstractC9888a
    /* JADX INFO: renamed from: d */
    public void mo39462d(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.f38417y;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.f38418a != null) {
            m40871y(aVar.f38418a, m40856v(cursor, this.f38412t));
        }
        if (aVar.f38419b != null) {
            String strM40856v = m40856v(cursor, this.f38414v);
            CharSequence charSequenceM40859k = strM40856v != null ? m40859k(strM40856v) : m40856v(cursor, this.f38413u);
            if (TextUtils.isEmpty(charSequenceM40859k)) {
                TextView textView = aVar.f38418a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f38418a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f38418a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f38418a.setMaxLines(1);
                }
            }
            m40871y(aVar.f38419b, charSequenceM40859k);
        }
        ImageView imageView = aVar.f38420c;
        if (imageView != null) {
            m40870x(imageView, m40866s(cursor), 4);
        }
        ImageView imageView2 = aVar.f38421d;
        if (imageView2 != null) {
            m40870x(imageView2, m40867t(cursor), 8);
        }
        int i12 = this.f38410r;
        if (i12 != 2 && (i12 != 1 || (i11 & 1) == 0)) {
            aVar.f38422e.setVisibility(8);
            return;
        }
        aVar.f38422e.setVisibility(0);
        aVar.f38422e.setTag(aVar.f38418a.getText());
        aVar.f38422e.setOnClickListener(this);
    }

    @Override // p356p3.AbstractC9890c, p356p3.AbstractC9888a
    /* JADX INFO: renamed from: g */
    public View mo39465g(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewMo39465g = super.mo39465g(context, cursor, viewGroup);
        viewMo39465g.setTag(new a(viewMo39465g));
        ((ImageView) viewMo39465g.findViewById(C6371f.f24391s)).setImageResource(this.f38408p);
        return viewMo39465g;
    }

    @Override // p356p3.AbstractC9888a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewMo39464f = mo39464f(this.f38406n, mo39461c(), viewGroup);
            if (viewMo39464f != null) {
                ((a) viewMo39464f.getTag()).f38418a.setText(e10.toString());
            }
            return viewMo39464f;
        }
    }

    @Override // p356p3.AbstractC9888a, android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e10);
            View viewMo39465g = mo39465g(this.f38406n, mo39461c(), viewGroup);
            if (viewMo39465g != null) {
                ((a) viewMo39465g.getTag()).f38418a.setText(e10.toString());
            }
            return viewMo39465g;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final Drawable m40858j(String str) {
        Drawable.ConstantState constantState = this.f38407o.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    /* JADX INFO: renamed from: k */
    public final CharSequence m40859k(CharSequence charSequence) {
        if (this.f38411s == null) {
            TypedValue typedValue = new TypedValue();
            this.f38406n.getTheme().resolveAttribute(C6366a.f24258O, typedValue, true);
            this.f38411s = this.f38406n.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f38411s, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    /* JADX INFO: renamed from: l */
    public final Drawable m40860l(ComponentName componentName) {
        PackageManager packageManager = this.f38406n.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, Barcode.FORMAT_ITF);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            Log.w("SuggestionsAdapter", "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("SuggestionsAdapter", e10.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final Drawable m40861m(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.f38407o.containsKey(strFlattenToShortString)) {
            Drawable drawableM40860l = m40860l(componentName);
            this.f38407o.put(strFlattenToShortString, drawableM40860l != null ? drawableM40860l.getConstantState() : null);
            return drawableM40860l;
        }
        Drawable.ConstantState constantState = this.f38407o.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.f38406n.getResources());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        m40857A(mo39461c());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        m40857A(mo39461c());
    }

    /* JADX INFO: renamed from: o */
    public final Drawable m40862o() {
        Drawable drawableM40861m = m40861m(this.f38405m.getSearchActivity());
        return drawableM40861m != null ? drawableM40861m : this.f38406n.getPackageManager().getDefaultActivityIcon();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f38404l.m1078S((CharSequence) tag);
        }
    }

    /* JADX INFO: renamed from: p */
    public final Drawable m40863p(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return m40864q(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.f38406n.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                    return drawableCreateFromStream;
                } catch (IOException e10) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e10);
                    return drawableCreateFromStream;
                }
            } catch (Throwable th2) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException e11) {
                    Log.e("SuggestionsAdapter", "Error closing icon stream for " + uri, e11);
                }
                throw th2;
            }
        } catch (FileNotFoundException e12) {
            Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
            return null;
        }
        Log.w("SuggestionsAdapter", "Icon not found: " + uri + ", " + e12.getMessage());
        return null;
    }

    /* JADX INFO: renamed from: q */
    public Drawable m40864q(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f38406n.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* JADX INFO: renamed from: r */
    public final Drawable m40865r(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int i10 = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f38406n.getPackageName() + "/" + i10;
            Drawable drawableM40858j = m40858j(str2);
            if (drawableM40858j != null) {
                return drawableM40858j;
            }
            Drawable drawableM30986f = C7418b.m30986f(this.f38406n, i10);
            m40872z(str2, drawableM30986f);
            return drawableM30986f;
        } catch (Resources.NotFoundException unused) {
            Log.w("SuggestionsAdapter", "Icon resource not found: " + str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableM40858j2 = m40858j(str);
            if (drawableM40858j2 != null) {
                return drawableM40858j2;
            }
            Drawable drawableM40863p = m40863p(Uri.parse(str));
            m40872z(str, drawableM40863p);
            return drawableM40863p;
        }
    }

    /* JADX INFO: renamed from: s */
    public final Drawable m40866s(Cursor cursor) {
        int i10 = this.f38415w;
        if (i10 == -1) {
            return null;
        }
        Drawable drawableM40865r = m40865r(cursor.getString(i10));
        return drawableM40865r != null ? drawableM40865r : m40862o();
    }

    /* JADX INFO: renamed from: t */
    public final Drawable m40867t(Cursor cursor) {
        int i10 = this.f38416x;
        if (i10 == -1) {
            return null;
        }
        return m40865r(cursor.getString(i10));
    }

    /* JADX INFO: renamed from: u */
    public Cursor m40868u(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query(BuildConfig.FLAVOR).fragment(BuildConfig.FLAVOR);
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f38406n.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    /* JADX INFO: renamed from: w */
    public void m40869w(int i10) {
        this.f38410r = i10;
    }

    /* JADX INFO: renamed from: x */
    public final void m40870x(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    /* JADX INFO: renamed from: y */
    public final void m40871y(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m40872z(String str, Drawable drawable) {
        if (drawable != null) {
            this.f38407o.put(str, drawable.getConstantState());
        }
    }
}
