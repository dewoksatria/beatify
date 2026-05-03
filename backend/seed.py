import os
from database import SessionLocal, engine
import models

models.Base.metadata.create_all(bind=engine)

def seed():
    db = SessionLocal()
    if db.query(models.Song).count() == 0:
        print("Seeding database...")
        # Add some sample songs
        # In a real app, these files would need to exist in the `media` directory.
        songs = [
            models.Song(
                title="Sample Song 1",
                artist="Artist A",
                album="Album X",
                duration=210,
                file_path="sample1.mp3",
                cover_image_path="cover1.jpg"
            ),
            models.Song(
                title="Sample Song 2",
                artist="Artist B",
                album="Album Y",
                duration=185,
                file_path="sample2.mp3",
                cover_image_path="cover2.jpg"
            )
        ]
        db.add_all(songs)
        db.commit()
        print("Database seeded.")
    else:
        print("Database already contains data.")
    db.close()

if __name__ == "__main__":
    # Create media directory if it doesn't exist
    os.makedirs("media", exist_ok=True)
    # Create dummy files so the stream endpoint doesn't fail 404 immediately
    with open("media/sample1.mp3", "wb") as f:
        f.write(b"dummy mp3 content")
    with open("media/sample2.mp3", "wb") as f:
        f.write(b"dummy mp3 content")
    with open("media/cover1.jpg", "wb") as f:
        f.write(b"dummy jpg content")
    with open("media/cover2.jpg", "wb") as f:
        f.write(b"dummy jpg content")
    seed()
