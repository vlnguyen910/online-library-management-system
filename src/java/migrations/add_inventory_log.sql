USE library_system
GO

--IVENTORY LOG TABLE
CREATE TABLE inventory_record (
	id INT PRIMARY KEY IDENTITY(1,1),
	book_id INT NOT NULL,
	create_date DATE NOT NULL,
	update_copies INT NOT NULL,
	description TEXT
	FOREIGN KEY (book_id) REFERENCES books(id) ON DELETE CASCADE
);