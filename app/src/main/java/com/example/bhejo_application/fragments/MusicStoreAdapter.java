package com.example.bhejo_application.fragments;

import android.app.Activity;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.bhejo_application.R;

/**
 * Created by nigelhenshaw on 1/06/2016.
 */
public class MusicStoreAdapter extends RecyclerView.Adapter<MusicStoreAdapter.ViewHolder> {

    private Cursor mMediaStoreCursor;
    private final Activity mActivity;
    private OnClickThumbListener mOnClickThumbListener;

    public interface OnClickThumbListener {
        void OnClickImage(Uri imageUri);
        void OnClickVideo(Uri videoUri);
    }
    public MusicStoreAdapter(Activity activity) {
        this.mActivity = activity;
//        this.mOnClickThumbListener = (OnClickThumbListener)activity;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_music, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        /*
        Bitmap bitmap = getBitmapFromMediaStore(position);
        if (bitmap != null) {
            holder.getImageView().setImageBitmap(bitmap);
        }
        */
        int dataIndex = mMediaStoreCursor.getColumnIndex(MediaStore.Files.FileColumns.DATA);

        mMediaStoreCursor.moveToPosition(position);

        String[] dataString = mMediaStoreCursor.getString(dataIndex).split("/");
        String musicName = dataString[dataString.length - 1];
        ((ViewHolder)holder).mTitleView.setText(musicName);
        Glide.with(mActivity)
                .load(getUriFromMediaStore(position))
                .centerCrop()
                .error(R.drawable.music_list_image)
                .into(holder.getImageView());
    }

    @Override
    public int getItemCount() {
        return (mMediaStoreCursor == null) ? 0 : mMediaStoreCursor.getCount();
    }

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        private final ImageView mImageView;
        private final TextView mTitleView;

        public ViewHolder(View itemView) {
            super(itemView);

            mImageView = (ImageView) itemView.findViewById(R.id.mediaStoreMusicView);
            mTitleView = (TextView) itemView.findViewById(R.id.musicTitle);
            mImageView.setOnClickListener(this);
            mTitleView.setOnClickListener(this);
        }

        public ImageView getImageView() {
            return mImageView;
        }

        public TextView getTitleView() {
            return mTitleView;
        }
        @Override
        public void onClick(View v) {
//            getOnClickUri(getAdapterPosition());
        }
    }

    private Cursor swapCursor(Cursor cursor) {
        if (mMediaStoreCursor == cursor) {
            return null;
        }
        Cursor oldCursor = mMediaStoreCursor;
        this.mMediaStoreCursor = cursor;
        if (cursor != null) {
            this.notifyDataSetChanged();
        }
        return oldCursor;
    }

    public void changeCursor(Cursor cursor) {
        Cursor oldCursor = swapCursor(cursor);
        if (oldCursor != null) {
            oldCursor.close();
        }
    }

    private Uri getBitmapFromMediaStore(int position) {
        int idIndex = mMediaStoreCursor.getColumnIndex(MediaStore.Files.FileColumns._ID);
        int mediaTypeIndex = mMediaStoreCursor.getColumnIndex(MediaStore.Files.FileColumns.MEDIA_TYPE);

        mMediaStoreCursor.moveToPosition(position);
        switch (mMediaStoreCursor.getInt(mediaTypeIndex)) {
            case MediaStore.Files.FileColumns.MEDIA_TYPE_AUDIO:
                return MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
//                        mActivity.getContentResolver(),
//                        mMediaStoreCursor.getLong(idIndex),
//                        MediaStore.Images.Thumbnails.MICRO_KIND,
//                        null
//                );
//            case MediaStore.Files.FileColumns.MEDIA_TYPE_VIDEO:
//                return MediaStore.Video.Thumbnails.getThumbnail(
//                    mActivity.getContentResolver(),
//                        mMediaStoreCursor.getLong(idIndex),
//                        MediaStore.Video.Thumbnails.MICRO_KIND,
//                        null
//                );
            default:
                return null;
        }
    }

    private Uri getUriFromMediaStore(int position) {
        int dataIndex = mMediaStoreCursor.getColumnIndex(MediaStore.Files.FileColumns.DATA);

        mMediaStoreCursor.moveToPosition(position);

        String dataString = mMediaStoreCursor.getString(dataIndex);
        Uri mediaUri = Uri.parse("file://" + dataString);
        return mediaUri;
    }

//    private void getOnClickUri(int position) {
//        int mediaTypeIndex = mMediaStoreCursor.getColumnIndex(MediaStore.Files.FileColumns.MEDIA_TYPE);
//        int dataIndex = mMediaStoreCursor.getColumnIndex(MediaStore.Files.FileColumns.DATA);
//
//        mMediaStoreCursor.moveToPosition(position);
//        String dataString = mMediaStoreCursor.getString(dataIndex);
//        String authorities = mActivity.getPackageName() + ".fileprovider";
//        Uri mediaUri = FileProvider.getUriForFile(mActivity, authorities, new File(dataString));
////        Uri mediaUri = Uri.parse("file://" + dataString);
//
//        switch (mMediaStoreCursor.getInt(mediaTypeIndex)) {
//            case MediaStore.Files.FileColumns.MEDIA_TYPE_IMAGE:
//                mOnClickThumbListener.OnClickImage(mediaUri);
//                break;
////            case MediaStore.Files.FileColumns.MEDIA_TYPE_VIDEO:
////                mOnClickThumbListener.OnClickVideo(mediaUri);
////                break;
//            default:
//        }
//
//    }
}
