
class FilePosition : 
	line : int
	column : int
	
	def __init__( self, ln : int, col : int ) :
		self.line = ln
		self.column = col
		
	def __repr__( self ) -> str : 
		return "( {}, {} )". format( self.line, self.column )
	
	def __str__( self ) -> str :
		return "line " + str( self.line ) + ", column " + str( self.column )
		
	# Fix me!!!
	def __hash__( self ) -> int :
		return hash((self.line, self.column)); 

	# Fix me!!!		
	def __eq__( self, other ) -> bool :
		if other is None:
			return False
		else:
			return self.line == other.line and self.column == other.column;
	
	# Fix me!!!
	def __lt__( self, other ) -> bool :
		if other is None:
			return False
		else:
			if self.line != other.line:
				return self.line < other.line;
			return self.column < other.column;
