import { useEffect, useMemo, useState } from 'react';

const DEFAULT_API_BASE_URL = 'http://localhost:8080';

function Notes() {
  const apiBaseUrl = useMemo(() => {
    return process.env.REACT_APP_NOTES_API_URL || DEFAULT_API_BASE_URL;
  }, []);

  const [notes, setNotes] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const [title, setTitle] = useState('');
  const [content, setContent] = useState('');
  const [editingId, setEditingId] = useState(null);

  const requestJson = async (path, options = {}) => {
    const response = await fetch(`${apiBaseUrl}${path}`, {
      headers: { 'Content-Type': 'application/json', ...(options.headers || {}) },
      ...options,
    });

    if (response.status === 204) return null;
    const data = await response.json().catch(() => null);

    if (!response.ok) {
      const message = data && data.message ? data.message : `Request failed (${response.status})`;
      throw new Error(message);
    }

    return data;
  };

  const loadNotes = async () => {
    setLoading(true);
    setError('');
    try {
      const data = await requestJson('/notes');
      setNotes(Array.isArray(data) ? data : []);
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to load notes');
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadNotes();
  }, []);

  const resetForm = () => {
    setTitle('');
    setContent('');
    setEditingId(null);
  };

  const onSubmit = async (e) => {
    e.preventDefault();
    setError('');

    try {
      if (editingId == null) {
        await requestJson('/notes', {
          method: 'POST',
          body: JSON.stringify({ title, content }),
        });
      } else {
        await requestJson(`/notes/${editingId}`, {
          method: 'PUT',
          body: JSON.stringify({ title, content }),
        });
      }
      resetForm();
      await loadNotes();
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to save note');
    }
  };

  const startEdit = (note) => {
    setEditingId(note.id);
    setTitle(note.title || '');
    setContent(note.content || '');
  };

  const onDelete = async (id) => {
    setError('');
    try {
      await requestJson(`/notes/${id}`, { method: 'DELETE' });
      if (editingId === id) resetForm();
      await loadNotes();
    } catch (err) {
      setError(err instanceof Error ? err.message : 'Failed to delete note');
    }
  };

  return (
    <div className="min-h-screen bg-secondary-50">
      <div className="bg-white shadow">
        <div className="container py-6">
          <h1 className="text-3xl font-bold">Notes</h1>
          <p className="text-secondary-600 mt-1">
            API: <span className="font-mono text-sm">{apiBaseUrl}</span>
          </p>
        </div>
      </div>

      <div className="container py-10 grid grid-cols-1 lg:grid-cols-2 gap-8">
        <div className="bg-white rounded-xl shadow-sm border p-6">
          <h2 className="text-xl font-semibold mb-4">
            {editingId == null ? 'Create Note' : `Edit Note #${editingId}`}
          </h2>

          {error ? (
            <div className="mb-4 rounded-md border border-red-200 bg-red-50 px-4 py-3 text-red-800">
              {error}
            </div>
          ) : null}

          <form className="space-y-4" onSubmit={onSubmit}>
            <div>
              <label className="block text-sm font-medium text-secondary-700 mb-1">Title</label>
              <input
                className="input"
                value={title}
                onChange={(e) => setTitle(e.target.value)}
                placeholder="e.g., Buy groceries"
              />
            </div>
            <div>
              <label className="block text-sm font-medium text-secondary-700 mb-1">Content</label>
              <textarea
                className="input min-h-[120px]"
                value={content}
                onChange={(e) => setContent(e.target.value)}
                placeholder="Write your note..."
              />
            </div>
            <div className="flex items-center gap-3">
              <button className="btn" type="submit">
                {editingId == null ? 'Create' : 'Save'}
              </button>
              {editingId != null ? (
                <button className="btn bg-secondary-700 hover:bg-secondary-800" type="button" onClick={resetForm}>
                  Cancel
                </button>
              ) : null}
              <button
                className="btn bg-secondary-700 hover:bg-secondary-800 ml-auto"
                type="button"
                onClick={loadNotes}
                disabled={loading}
              >
                {loading ? 'Refreshing…' : 'Refresh'}
              </button>
            </div>
          </form>
        </div>

        <div className="bg-white rounded-xl shadow-sm border p-6">
          <div className="flex items-center justify-between mb-4">
            <h2 className="text-xl font-semibold">All Notes</h2>
            <span className="text-sm text-secondary-600">{notes.length} total</span>
          </div>

          {loading ? (
            <div className="text-secondary-600">Loading…</div>
          ) : notes.length === 0 ? (
            <div className="text-secondary-600">No notes yet.</div>
          ) : (
            <div className="space-y-3">
              {notes.map((note) => (
                <div key={note.id} className="rounded-lg border p-4">
                  <div className="flex items-start justify-between gap-4">
                    <div className="min-w-0">
                      <div className="font-semibold truncate">
                        {note.title || <span className="text-secondary-500">(untitled)</span>}
                      </div>
                      <div className="text-secondary-700 mt-1 whitespace-pre-wrap break-words">
                        {note.content || <span className="text-secondary-500">(no content)</span>}
                      </div>
                      <div className="text-xs text-secondary-500 mt-2">
                        id: {note.id}
                      </div>
                    </div>
                    <div className="flex shrink-0 gap-2">
                      <button className="btn py-2 px-3" type="button" onClick={() => startEdit(note)}>
                        Edit
                      </button>
                      <button
                        className="btn bg-red-600 hover:bg-red-700 py-2 px-3"
                        type="button"
                        onClick={() => onDelete(note.id)}
                      >
                        Delete
                      </button>
                    </div>
                  </div>
                </div>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default Notes;

